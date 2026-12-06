import static java.util.Arrays.fill;
import java.util.HashMap;

import java.util.Map;

public class Problem {
    
    public String problemPart1(String[] input) {
        Map<String, String> instructionsMap = new HashMap<>();
        for (String line : input) {
            String[] parts = line.split(" is ");
            instructionsMap.put(parts[0], parts[1]);
        }

        String shovelInstruction = instructionsMap.get("SHOVEL");

        String shovelLocation = traverseShovelInstruction(shovelInstruction, instructionsMap);

        return shovelLocation;
    }

    public String traverseShovelInstruction(String instruction, Map<String, String> instructionsMap) {
        // Terminating case
        if (instruction.startsWith("at ")) {
            String location = instruction.substring(3);
            return location;
        }

        // Recursive cases
        if (instruction.contains("from")) {
            String[] parts = instruction.split(" from ");
            String fromLocation = parts[1];
            String fromLocationInstruction = instructionsMap.get(fromLocation);
            
            // Get fromLocation
            String resolvedFromLocation = traverseShovelInstruction(fromLocationInstruction, instructionsMap);
            
            // Apply offsets to resolvedFromLocation
            String[] offsets = parts[0].split(",");
            int offsetX = Integer.parseInt(offsets[0]);
            int offsetY = Integer.parseInt(offsets[1]);
            String[] resolvedParts = resolvedFromLocation.split(",");
            int resolvedX = Integer.parseInt(resolvedParts[0]);
            int resolvedY = Integer.parseInt(resolvedParts[1]);
            resolvedX += offsetX;
            resolvedY += offsetY;
            resolvedFromLocation = resolvedX + "," + resolvedY;
            
            return resolvedFromLocation;
        }

        if (instruction.startsWith("between ")) {
            String[] parts = instruction.substring(8).split(" and ");
            String location1 = parts[0];
            String location2 = parts[1];

            String location1Instruction = instructionsMap.get(location1);
            String location2Instruction = instructionsMap.get(location2);

            String resolvedLocation1 = traverseShovelInstruction(location1Instruction, instructionsMap);
            String resolvedLocation2 = traverseShovelInstruction(location2Instruction, instructionsMap);

            String[] resolvedParts1 = resolvedLocation1.split(",");
            String[] resolvedParts2 = resolvedLocation2.split(",");
            int x1 = Integer.parseInt(resolvedParts1[0]);
            int y1 = Integer.parseInt(resolvedParts1[1]);
            int x2 = Integer.parseInt(resolvedParts2[0]);
            int y2 = Integer.parseInt(resolvedParts2[1]);

            int midX = (x1 + x2) / 2;
            int midY = (y1 + y2) / 2;

            return midX + "," + midY;
        }

        return "ERROR";
    }

    public String problemPart2(String[] input, String targetLocation) {
        // Stuck with traversing, use linear algebra instead.
        Map<String, Integer> locationIndexMap = new HashMap<>(); // Index all location names from 0
        for (String line : input) {
            String[] parts = line.split(" is ");
            if (!locationIndexMap.containsKey(parts[0]))
                locationIndexMap.put(parts[0], locationIndexMap.size());
            if (parts[1].contains("from")) {
                String fromLocation = parts[1].split(" from ")[1];
                if (!locationIndexMap.containsKey(fromLocation))
                    locationIndexMap.put(fromLocation, locationIndexMap.size());
            }
            if (parts[1].contains("between")) {
                String[] betweenParts = parts[1].substring(8).split(" and ");
                for (String location : betweenParts) {
                    if (!locationIndexMap.containsKey(location))
                        locationIndexMap.put(location, locationIndexMap.size());
                }
            }
        }

        int locationsCount = locationIndexMap.size();
        int rhsXIndex = locationsCount;
        int rhsYIndex = locationsCount + 1;
        
        // equations is matrix where rows are input instructions and columns are location indices plus rhsX and rhsY values
        double[][] equations = new double[input.length][locationsCount + 2]; // +2 for rhsXValue and rhsYValue

        for (int i = 0; i < input.length; i++) {
            String[] parts = input[i].split(" is ");
            int locationIndex = locationIndexMap.get(parts[0]);
            String instruction = parts[1];

            if (instruction.startsWith("at ")) {
                String[] locationCoordinate = instruction.substring(3).split(",");
                equations[i][locationIndex] = 1;
                equations[i][rhsXIndex] = Integer.parseInt(locationCoordinate[0]);
                equations[i][rhsYIndex] = Integer.parseInt(locationCoordinate[1]);
            }
            if (instruction.startsWith("between ")) {
                String[] betweenParts = instruction.substring(8).split(" and ");
                equations[i][locationIndex] += 2;
                equations[i][locationIndexMap.get(betweenParts[0])] -= 1;
                equations[i][locationIndexMap.get(betweenParts[1])] -= 1;
            }
            if (instruction.contains("from")) {
                String[] fromParts = instruction.split(" from ");
                String[] offsets = fromParts[0].split(",");
                int offsetX = Integer.parseInt(offsets[0]);
                int offsetY = Integer.parseInt(offsets[1]);
                String fromLocation = fromParts[1];
                equations[i][locationIndex] = 1;
                equations[i][locationIndexMap.get(fromLocation)] -= 1;
                equations[i][rhsXIndex] = offsetX;
                equations[i][rhsYIndex] = offsetY;
            }
        }

        // Use Gauss-Jordan elimination to solve the equations
        int[] pivotRowOfColumn = gaussJordan(equations, locationsCount);

        int targetLocationIndex = locationIndexMap.get(targetLocation);
        int pivotRowIndex = pivotRowOfColumn[targetLocationIndex];
        double targetX = equations[pivotRowIndex][rhsXIndex];
        double targetY = equations[pivotRowIndex][rhsYIndex];
        String result = Integer.toString((int) targetX) + "," + Integer.toString((int) targetY);

        return result;
    }

    // Reduces equations in place. Returns, for each unknown column, the row holding its pivot, or -1 if it has none.
    public int[] gaussJordan(double[][] equations, int unknownsCount) {
        int rows = equations.length;
        int pivotRow = 0;
        int[] pivotRowOfColumn = new int[unknownsCount];
        fill(pivotRowOfColumn, -1);

        for (int col = 0; col < unknownsCount && pivotRow < rows; col++) {
            int best = pivotRow;
            for (int r = pivotRow + 1; r < rows; r++) {
                if (Math.abs(equations[r][col]) > Math.abs(equations[best][col])) best = r;
            }
            if (Math.abs(equations[best][col]) < 1e-9) continue;

            double[] tmp = equations[pivotRow];
            equations[pivotRow] = equations[best];
            equations[best] = tmp;

            double pivot = equations[pivotRow][col];
            for (int c = 0; c < equations[pivotRow].length; c++) equations[pivotRow][c] /= pivot;

            for (int r = 0; r < rows; r++) {
                if (r == pivotRow) continue;
                double factor = equations[r][col];
                if (factor == 0) continue;
                for (int c = 0; c < equations[r].length; c++) equations[r][c] -= factor * equations[pivotRow][c];
            }

            pivotRowOfColumn[col] = pivotRow;
            pivotRow++;
        }
        return pivotRowOfColumn;
    }
}