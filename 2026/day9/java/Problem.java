import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Problem {
    
    public long problemPart1(String[] input) {
        String[] updatedInput = fillTraces(input);

        String[][] grid = new String[updatedInput.length][updatedInput[0].length()];
        for (int i = 0; i < updatedInput.length; i++) {
            for (int j = 0; j < updatedInput[i].length(); j++) {
                grid[i][j] = String.valueOf(updatedInput[i].charAt(j));
            }
        }

        long totalTime = calculateTime(grid);

        return totalTime;
    }

    public long calculateTime(String[][] grid) {
        long totalTime = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                int positionFactor = 1 + i + (j * 1000);
                if (grid[i][j].equals("|"))
                    totalTime += 2 * positionFactor;
                if (grid[i][j].equals("-"))
                    totalTime += 3 * positionFactor;
                if (grid[i][j].equals("F"))
                    totalTime += 5 * positionFactor;
                if (grid[i][j].equals("7"))
                    totalTime += 7 * positionFactor;
                if (grid[i][j].equals("L"))
                    totalTime += 11 * positionFactor;
                if (grid[i][j].equals("J"))
                    totalTime += 13 * positionFactor;
            }
        }

        return totalTime;
    }

    public String[] fillTraces(String[] input) {
        String [][] grid = new String[input.length][input[0].length()];
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length(); j++)
                grid[i][j] = String.valueOf(input[i].charAt(j));
        }

        // Set the corner traces
        if (grid[0][0].equals("."))
            grid[0][0] = "F"; // Top left corner
        if (grid[0][grid[0].length - 1].equals("."))
            grid[0][grid[0].length - 1] = "7"; // Top right corner
        if (grid[grid.length - 1][0].equals("."))
            grid[grid.length - 1][0] = "L"; // Bottom left corner
        if (grid[grid.length - 1][grid[0].length - 1].equals("."))
            grid[grid.length - 1][grid[0].length - 1] = "J"; // Bottom right corner

        boolean stable = false;

        while (!stable) { // Iterate until no change is made
            stable = true;
            for (int row = 0; row < grid.length; row++) {
                for (int col = 0; col < grid[row].length; col++) {
                    if (grid[row][col].equals(".")) { // If the current cell is dot, try to update it if possible
                        String currentCellUpdate = getCurrentCellUpdate(grid, row, col);
                        if (!currentCellUpdate.equals(".")) {
                            grid[row][col] = currentCellUpdate;
                            stable = false; // Mark as unstable since a change was made
                        }
                    }
                }
            }
        }

        // Convert the grid to output
        String[] output = new String[grid.length];
        for (int i = 0; i < grid.length; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < grid[i].length; j++)
                sb.append(grid[i][j]);
            output[i] = sb.toString();
        }

        return output;
    }

    public String getCurrentCellUpdate(String[][] grid, int row, int col) {
        Map<String, String> inDirections = new HashMap<>();
        Set<String> dotLocations = new HashSet<>();
        
        // Left neighbour
        if (col-1 >= 0) {
            String leftNeighbour = grid[row][col-1];
            if (leftNeighbour.equals("."))
                dotLocations.add("left");
            if (leftNeighbour.equals("-") || leftNeighbour.equals("L") || leftNeighbour.equals("F"))
                inDirections.put("left", leftNeighbour);
        }

        // Right neighbour
        if (col+1 < grid[row].length) {
            String rightNeighbour = grid[row][col+1];
            if (rightNeighbour.equals("."))
                dotLocations.add("right");
            if (rightNeighbour.equals("-") || rightNeighbour.equals("7") || rightNeighbour.equals("J"))
                inDirections.put("right", rightNeighbour);
        }

        // Down neighbour
        if (row+1 < grid.length) {
            String downNeighbour = grid[row+1][col];
            if (downNeighbour.equals("."))
                dotLocations.add("down");
            if (downNeighbour.equals("|") || downNeighbour.equals("L") || downNeighbour.equals("J"))
                inDirections.put("down", downNeighbour);
        }

        // Up neighbour
        if (row-1 >= 0) {
            String upNeighbour = grid[row-1][col];
            if (upNeighbour.equals("."))
                dotLocations.add("up");
            if (upNeighbour.equals("|") || upNeighbour.equals("7") || upNeighbour.equals("F"))
                inDirections.put("up", upNeighbour);
        }

        if (inDirections.size() == 2) { // There are exactly 2 incoming directions
            if (inDirections.containsKey("left") && inDirections.containsKey("right"))
                return "-";
            if (inDirections.containsKey("down") && inDirections.containsKey("up"))
                return "|";
            if (inDirections.containsKey("left") && inDirections.containsKey("up"))
                return "J";
            if (inDirections.containsKey("left") && inDirections.containsKey("down"))
                return "7";
            if (inDirections.containsKey("down") && inDirections.containsKey("right"))
                return "F";
            if (inDirections.containsKey("right") && inDirections.containsKey("up"))
                return "L";
        }

        if (inDirections.size() == 1) { // There is exactly 1 incoming direction
            if (dotLocations.size() == 1) { // There is exactly 1 dot location
                if (inDirections.containsKey("left") && dotLocations.contains("right"))
                    return "-";
                if (inDirections.containsKey("right") && dotLocations.contains("left"))
                    return "-";
                if (inDirections.containsKey("up") && dotLocations.contains("down"))
                    return "|";
                if (inDirections.containsKey("down") && dotLocations.contains("up"))
                    return "|";
                if (inDirections.containsKey("left") && dotLocations.contains("up"))
                    return "J";
                if (inDirections.containsKey("up") && dotLocations.contains("left"))
                    return "J";
                if (inDirections.containsKey("left") && dotLocations.contains("down"))
                    return "7";
                if (inDirections.containsKey("down") && dotLocations.contains("left"))
                    return "7";
                if (inDirections.containsKey("right") && dotLocations.contains("down"))
                    return "F";
                if (inDirections.containsKey("down") && dotLocations.contains("right"))
                    return "F";
                if (inDirections.containsKey("up") && dotLocations.contains("right"))
                    return "L";
                if (inDirections.containsKey("right") && dotLocations.contains("up"))
                    return "L";
            }
        }

        if (dotLocations.size() == 2) { // There are exactly 2 dot locations
            if (inDirections.size() == 0) { // There is no incoming direction
                if (dotLocations.contains("left") && dotLocations.contains("right"))
                    return "-";
                if (dotLocations.contains("up") && dotLocations.contains("down"))
                    return "|";
                if (dotLocations.contains("left") && dotLocations.contains("up"))
                    return "J";
                if (dotLocations.contains("left") && dotLocations.contains("down"))
                    return "7";
                if (dotLocations.contains("down") && dotLocations.contains("right"))
                    return "F";
                if (dotLocations.contains("right") && dotLocations.contains("up"))
                    return "L";
            }
        }

        return ".";
    }

    public long problemPart2(String[] input) {
        String[] updatedInput = fillTraces2(input);

        String[][] grid = new String[updatedInput.length][updatedInput[0].length()];
        for (int i = 0; i < updatedInput.length; i++) {
            for (int j = 0; j < updatedInput[i].length(); j++) {
                grid[i][j] = String.valueOf(updatedInput[i].charAt(j));
            }
        }

        long totalTime = calculateTime(grid);

        return totalTime;
    }

    public String[] fillTraces2(String[] input) {
        String[] updatedInput = fillTraces(input);

        // Tried DFS, worked fast on the examples but very slow on the real input.

        int totalCells = 0;
        String[][] grid = new String[updatedInput.length][updatedInput[0].length()];
        for (int i = 0; i < updatedInput.length; i++) {
            for (int j = 0; j < updatedInput[i].length(); j++) {
                grid[i][j] = String.valueOf(updatedInput[i].charAt(j));
                if (!grid[i][j].equals("#"))
                    totalCells++;
                if (grid[i][j].equals("."))
                    grid[i][j] = "|-F7LJ";
            }
        }

        Deque<String> pending = new ArrayDeque<>();
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++)
                pending.add(row + "," + col);
        }
        solveTraces(grid, pending, totalCells); // Solve grid in place
        String[] result = new String[grid.length];
        for (int row = 0; row < grid.length; row++)
            result[row] = String.join("", grid[row]);
        return result;
    }

    private boolean solveTraces(String[][] grid, Deque<String> pending, int totalCells) {
        // Terminating cases
        boolean compatible = propagate(grid, pending);
        if (!compatible)
            return false;

        boolean smallLoop = hasSmallLoop(grid, totalCells);
        if (smallLoop)
            return false;

        // Get . coordinates with the fewest possible direction choices
        String best = "";
        int fewest = Integer.MAX_VALUE;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                int count = grid[row][col].length();
                if (count > 1 && count < fewest) {
                    best = row + "," + col;
                    fewest = count;
                    if (fewest == 2)
                        break;
                }
            }
            if (fewest == 2)
                break;
        }

        // Terminating case
        // If every tile is fixed, rejecting smaller loops already verifies the full loop.
        if (best.isEmpty())
            return true;

        String[] coordinates = best.split(",");
        int bestRow = Integer.parseInt(coordinates[0]);
        int bestCol = Integer.parseInt(coordinates[1]);
        String choices = grid[bestRow][bestCol];
        for (int i = 0; i < choices.length(); i++) {
            String[][] branch = new String[grid.length][];
            for (int row = 0; row < grid.length; row++) {
                branch[row] = grid[row].clone();
            }
            branch[bestRow][bestCol] = String.valueOf(choices.charAt(i));
            Deque<String> changed = new ArrayDeque<>();
            changed.add(best);
            
            // Recursive case
            boolean solved = solveTraces(branch, changed, totalCells);
            if (solved) {
                for (int row = 0; row < grid.length; row++)
                    grid[row] = branch[row];
                return true;
            }
        }
        return false;
    }

    private boolean propagate(String[][] grid, Deque<String> pending) {
        String opensUp = "|LJ";
        String opensRight = "-FL";
        String opensDown = "|F7";
        String opensLeft = "-7J";

        while (!pending.isEmpty()) {
            String[] coordinates = pending.removeFirst().split(",");
            int row = Integer.parseInt(coordinates[0]);
            int col = Integer.parseInt(coordinates[1]);

            boolean upCompatible = checkNeighbor(grid, pending, row, col, row - 1, col, opensUp, opensDown);
            if (!upCompatible)
                return false;
            boolean rightCompatible = checkNeighbor(grid, pending, row, col, row, col + 1, opensRight, opensLeft);
            if (!rightCompatible)
                return false;
            boolean downCompatible = checkNeighbor(grid, pending, row, col, row + 1, col, opensDown, opensUp);
            if (!downCompatible)
                return false;
            boolean leftCompatible = checkNeighbor(grid, pending, row, col, row, col - 1, opensLeft, opensRight);
            if (!leftCompatible)
                return false;
        }
        return true;
    }

    private boolean checkNeighbor(String[][] grid, Deque<String> pending, int row, int col, int neighborRow, int neighborCol, String opensHere, String opensBack) {
        String choices = grid[row][col];
        boolean outsideGrid = neighborRow < 0 || neighborRow >= grid.length;
        if (!outsideGrid) {
            int rowLength = grid[neighborRow].length;
            outsideGrid = neighborCol < 0 || neighborCol >= rowLength;
        }

        if (outsideGrid) {
            String allowed = keepMatching(choices, opensHere, false);
            if (allowed.isEmpty())
                return false;
            if (allowed.length() < choices.length()) {
                grid[row][col] = allowed;
                pending.add(row + "," + col);
            }
            return true;
        }

        String open = keepMatching(choices, opensHere, true);
        if (!open.isEmpty() && open.length() < choices.length())
            return true;
        String neighbor = grid[neighborRow][neighborCol];
        String allowed = keepMatching(neighbor, opensBack, !open.isEmpty());
        if (allowed.isEmpty())
            return false;
        if (allowed.length() < neighbor.length()) {
            grid[neighborRow][neighborCol] = allowed;
            pending.add(neighborRow + "," + neighborCol);
        }
        return true;
    }

    private String keepMatching(String choices, String openingTiles, boolean open) {
        for (int i = 0; i < choices.length(); i++) {
            char candidate = choices.charAt(i);
            boolean candidateOpens = openingTiles.indexOf(candidate) >= 0;
            if (candidateOpens != open) {
                StringBuilder remaining = new StringBuilder(choices.substring(0, i));
                for (int j = i + 1; j < choices.length(); j++) {
                    char tile = choices.charAt(j);
                    boolean tileOpens = openingTiles.indexOf(tile) >= 0;
                    if (tileOpens == open)
                        remaining.append(tile);
                }
                return remaining.toString();
            }
        }
        return choices;
    }

    private boolean hasSmallLoop(String[][] grid, int totalCells) {
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        Deque<String> pending = new ArrayDeque<>();
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[row].length; col++) {
                if (seen[row][col] || grid[row][col].equals("#"))
                    continue;

                int size = 0;
                boolean closed = true;
                seen[row][col] = true;
                pending.add(row + "," + col);
                while (!pending.isEmpty()) {
                    String[] coordinates = pending.removeFirst().split(",");
                    int cellRow = Integer.parseInt(coordinates[0]);
                    int cellCol = Integer.parseInt(coordinates[1]);
                    size++;
                    int forcedCount = 0;
                    String choices = grid[cellRow][cellCol];
                    if (followForcedConnection(choices, "|LJ", cellRow - 1, cellCol, seen, pending))
                        forcedCount++;
                    if (followForcedConnection(choices, "-FL", cellRow, cellCol + 1, seen, pending))
                        forcedCount++;
                    if (followForcedConnection(choices, "|F7", cellRow + 1, cellCol, seen, pending))
                        forcedCount++;
                    if (followForcedConnection(choices, "-7J", cellRow, cellCol - 1, seen, pending))
                        forcedCount++;
                    if (forcedCount != 2)
                        closed = false;
                }
                if (closed && size < totalCells)
                    return true;
            }
        }
        return false;
    }

    private boolean followForcedConnection(String choices, String openingTiles, int row, int col, boolean[][] seen, Deque<String> pending) {
        if (keepMatching(choices, openingTiles, true).length() != choices.length())
            return false;
        if (!seen[row][col]) {
            seen[row][col] = true;
            pending.add(row + "," + col);
        }
        return true;
    }
}