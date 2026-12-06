import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.List;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Problem {
    
    public int problemPart1(String[] input) {
        // Light connections map
        Map<Integer, Set<Integer>> lightsMap = new HashMap<>();
        for (String line : input) {
            String[] lineConnections = line.split("-");
            int from = Integer.parseInt(lineConnections[0]);
            String[] toConnections = lineConnections[1].split(",");
            Set<Integer> toList = new HashSet<>();
            for (String to : toConnections) {
                int toInt = Integer.parseInt(to);
                toList.add(toInt);
            }
            if (lightsMap.containsKey(from)) {
                lightsMap.get(from).addAll(toList);
            } else {
                lightsMap.put(from, toList);
            }
            for (int to : toList) {
                if (lightsMap.containsKey(to)) {
                    lightsMap.get(to).add(from);
                } else {
                    Set<Integer> reverseList = new HashSet<>();
                    reverseList.add(from);
                    lightsMap.put(to, reverseList);
                }
            }
        }

        int middleLight = -1;

        // Get 4 corners
        List<Integer> cornerLights = new ArrayList<>();
        for (Map.Entry<Integer, Set<Integer>> entry : lightsMap.entrySet()) {
            int fromLight = entry.getKey();
            Set<Integer> toLights = entry.getValue();
            if (toLights.size() == 2) // Corner detection
                cornerLights.add(fromLight);
        }

        // BFS from 4 corners
        List<Map<Integer, Integer>> bfsResults = new ArrayList<>();
        for (int corner : cornerLights) {
            bfsResults.add(bfs(corner, lightsMap));
        }

        // Get common light with minimum distance from 4 corners
        Map<Integer, Integer> firstResult = bfsResults.get(0);
        for (int light : firstResult.keySet()) {
            int currentDistance = firstResult.get(light);
            if (bfsResults.get(1).get(light) == currentDistance &&
                bfsResults.get(2).get(light) == currentDistance &&
                bfsResults.get(3).get(light) == currentDistance) {
                middleLight = light;
                break;
            }
        }
        
        return middleLight;
    }

    private Map<Integer, Integer> bfs(int fromLight, Map<Integer,Set<Integer>> lightsMap) {
        Map<Integer, Integer> distanceMap = new HashMap<>();
        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(fromLight);
        visited.add(fromLight);
        distanceMap.put(fromLight, 0);

        while (!queue.isEmpty()) {
            int current = queue.remove();
            int currentDistance = distanceMap.get(current);
            for (int neighbor : lightsMap.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    distanceMap.put(neighbor, currentDistance + 1);
                }
            }
        }

        return distanceMap;
    }

    public String problemPart2(String[] input, String oneCoordinate, String twoCoordinate, String threeCoordinate, int lightID) {
        // Light connections map
        Map<Integer, Set<Integer>> lightsMap = new HashMap<>();
        for (String line : input) {
            String[] lineConnections = line.split("-");
            int from = Integer.parseInt(lineConnections[0]);
            String[] toConnections = lineConnections[1].split(",");
            Set<Integer> toList = new HashSet<>();
            for (String to : toConnections) {
                int toInt = Integer.parseInt(to);
                toList.add(toInt);
            }
            if (lightsMap.containsKey(from)) {
                lightsMap.get(from).addAll(toList);
            } else {
                lightsMap.put(from, toList);
            }
            for (int to : toList) {
                if (lightsMap.containsKey(to)) {
                    lightsMap.get(to).add(from);
                } else {
                    Set<Integer> reverseList = new HashSet<>();
                    reverseList.add(from);
                    lightsMap.put(to, reverseList);
                }
            }
        }

        // Get 4 corners
        List<Integer> cornerLights = new ArrayList<>();
        for (Map.Entry<Integer, Set<Integer>> entry : lightsMap.entrySet()) {
            int fromLight = entry.getKey();
            Set<Integer> toLights = entry.getValue();
            if (toLights.size() == 2) // Corner detection
                cornerLights.add(fromLight);
        }

        // Get the first corner
        int firstCorner = cornerLights.get(0);
        Map<Integer, Integer> firstCornerDistanceMap = bfs(firstCorner, lightsMap);

        // Get opposite corner of first corner
        int oppositeCorner = firstCorner;
        for (int corner : cornerLights) {
            if (firstCornerDistanceMap.get(corner) > firstCornerDistanceMap.get(oppositeCorner))
                oppositeCorner = corner;
        }

        // Get the second corner that is not the first or opposite corner
        int secondCorner = firstCorner;
        for (int corner : cornerLights) {
            if (corner != firstCorner && corner != oppositeCorner) {
                secondCorner = corner;
                break;
            }
        }
        Map<Integer, Integer> secondCornerDistanceMap = bfs(secondCorner, lightsMap);

        // Calculate relative coordinates and store them in a map
        Map<Integer, int[]> lightCoordinates = new HashMap<>();
        int firstSecondDistance = firstCornerDistanceMap.get(secondCorner);
        for (Integer light : lightsMap.keySet()) {
            int col = (firstCornerDistanceMap.get(light) - secondCornerDistanceMap.get(light) + firstSecondDistance) / 2;
            int row = firstCornerDistanceMap.get(light) - col;
            lightCoordinates.put(light, new int[]{col, row});
        }

        // Use one coordinate as anchor for rotating and translating the grid
        int[] anchor = lightCoordinates.get(1);
        String[] anchorCoordinate = oneCoordinate.split(",");
        int anchorCol = Integer.parseInt(anchorCoordinate[0]);
        int anchorRow = Integer.parseInt(anchorCoordinate[1]);
        int[] signs = {1, -1};

        for (boolean swap : new boolean[]{true, false}) {
            for (int colSign : signs) {
                for (int rowSign : signs) {
                    String currentTwoCoordinate = toWorld(lightCoordinates.get(2), anchor, anchorCol, anchorRow, swap, colSign, rowSign);
                    String currentThreeCoordinate = toWorld(lightCoordinates.get(3), anchor, anchorCol, anchorRow, swap, colSign, rowSign);

                    // If light 2 and 3 match the given coordinates, return the coordinate of the requested light ID
                    if (currentTwoCoordinate.equals(twoCoordinate) && currentThreeCoordinate.equals(threeCoordinate))
                        return toWorld(lightCoordinates.get(lightID), anchor, anchorCol, anchorRow, swap, colSign, rowSign);
                }
            }
        }

        return "-1,-1";
    }

    public String toWorld(int[] light, int[] origin, int originX, int originY, boolean swap, int xSign, int ySign) {
        int colOffset = light[0] - origin[0];
        int rowOffset = light[1] - origin[1];

        int x = originX + xSign * (swap ? rowOffset : colOffset);
        int y = originY + ySign * (swap ? colOffset : rowOffset);
        return x + "," + y;
    }
}