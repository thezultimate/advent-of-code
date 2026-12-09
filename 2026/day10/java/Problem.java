import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class Problem {
    public long problemPart1(String[] input) {
        long inputFewerInstructions = 1;

        List<String> currentGrid = new ArrayList<>();
        for (String line : input) {
            if (line.length() == 0) {
                String[][] grid = new String[currentGrid.size()][];
                for (int i = 0; i < currentGrid.size(); i++)
                    grid[i] = currentGrid.get(i).split("");
                int currentGridFewestInstructions = getFewestInstructions(grid);
                inputFewerInstructions *= currentGridFewestInstructions;
                currentGrid.clear();
            } else
                currentGrid.add(line);
        }

        if (!currentGrid.isEmpty()) {
            String[][] grid = new String[currentGrid.size()][];
            for (int i = 0; i < currentGrid.size(); i++)
                grid[i] = currentGrid.get(i).split("");
            int currentGridFewestInstructions = getFewestInstructions(grid);
            inputFewerInstructions *= currentGridFewestInstructions;
            currentGrid.clear();
        }

        return inputFewerInstructions;
    }

    public int getFewestInstructions(String[][] grid) {
        int totalFewestInstructions = 0;

        List<String> robotStartCoordinatesList = new ArrayList<>();
        List<String> shelterCoordinatesList = new ArrayList<>();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j].equals("@")) {
                    String currentCoordinates = i + "," + j;
                    robotStartCoordinatesList.add(currentCoordinates);
                }
                if (grid[i][j].equals("S")) {
                    String currentCoordinates = i + "," + j;
                    shelterCoordinatesList.add(currentCoordinates);
                }
            }
        }

        for (int i = 0; i < robotStartCoordinatesList.size(); i++) {
            String robotCoordinates = robotStartCoordinatesList.get(i);
            String shelterCoordinates = shelterCoordinatesList.get(i);
            int fewestInstructions = bfs(grid, robotCoordinates, shelterCoordinates);
            totalFewestInstructions += fewestInstructions;
        }

        return totalFewestInstructions;
    }

    public record CoordinatesTuple(String coordinates, int instructions) {}

    public int bfs(String[][] grid, String robotCoordinates, String shelterCoordinates) {
        Deque<CoordinatesTuple> Q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        CoordinatesTuple start = new CoordinatesTuple(robotCoordinates, 0);
        visited.add(robotCoordinates);
        Q.add(start);

        while (!Q.isEmpty()) {
            CoordinatesTuple current = Q.remove();
            String currentCoordinates = current.coordinates();
            if (currentCoordinates.equals(shelterCoordinates)) // Reached shelter
                return current.instructions();
            
            // Left
            String[] parts = currentCoordinates.split(",");
            int row = Integer.parseInt(parts[0]);
            int col = Integer.parseInt(parts[1]);
            if (col-1 >= 0 && !grid[row][col-1].equals("#")) {
                String leftCoordinates = row + "," + (col-1);
                if (!visited.contains(leftCoordinates)) {
                    visited.add(leftCoordinates);
                    CoordinatesTuple leftTuple = new CoordinatesTuple(leftCoordinates, current.instructions() + 1);
                    Q.add(leftTuple);
                }
            }

            // Down
            if (row+1 < grid.length && !grid[row+1][col].equals("#")) {
                String downCoordinates = (row+1) + "," + col;
                if (!visited.contains(downCoordinates)) {
                    visited.add(downCoordinates);
                    CoordinatesTuple downTuple = new CoordinatesTuple(downCoordinates, current.instructions() + 1);
                    Q.add(downTuple);
                }
            }

            // Right
            if (col+1 < grid[row].length && !grid[row][col+1].equals("#")) {
                String rightCoordinates = row + "," + (col+1);
                if (!visited.contains(rightCoordinates)) {
                    visited.add(rightCoordinates);
                    CoordinatesTuple rightTuple = new CoordinatesTuple(rightCoordinates, current.instructions() + 1);
                    Q.add(rightTuple);
                }
            }
            
            // Up
            if (row-1 >= 0 && !grid[row-1][col].equals("#")) {
                String upCoordinates = (row-1) + "," + col;
                if (!visited.contains(upCoordinates)) {
                    visited.add(upCoordinates);
                    CoordinatesTuple upTuple = new CoordinatesTuple(upCoordinates, current.instructions() + 1);
                    Q.add(upTuple);
                }
            }
        }

        return 0;
    }

    public long problemPart2(String[] input) {
        long inputFewerInstructions = 1;

        List<String> currentGrid = new ArrayList<>();
        for (String line : input) {
            if (line.length() == 0) {
                String[][] grid = new String[currentGrid.size()][];
                for (int i = 0; i < currentGrid.size(); i++)
                    grid[i] = currentGrid.get(i).split("");
                int currentGridFewestInstructions = getFewestInstructions2(grid);
                inputFewerInstructions *= currentGridFewestInstructions;
                currentGrid.clear();
            } else
                currentGrid.add(line);
        }

        if (!currentGrid.isEmpty()) {
            String[][] grid = new String[currentGrid.size()][];
            for (int i = 0; i < currentGrid.size(); i++)
                grid[i] = currentGrid.get(i).split("");
            int currentGridFewestInstructions = getFewestInstructions2(grid);
            inputFewerInstructions *= currentGridFewestInstructions;
            currentGrid.clear();
        }

        return inputFewerInstructions;
    }

    public int getFewestInstructions2(String[][] grid) {
        // Slow, but acceptable

        List<String> robotStartCoordinatesList = new ArrayList<>();
        List<String> shelterCoordinatesList = new ArrayList<>();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j].equals("@")) {
                    String currentCoordinates = i + "," + j;
                    robotStartCoordinatesList.add(currentCoordinates);
                }
                if (grid[i][j].equals("S")) {
                    String currentCoordinates = i + "," + j;
                    shelterCoordinatesList.add(currentCoordinates);
                }
            }
        }

        return bfs2(grid, robotStartCoordinatesList, shelterCoordinatesList);
    }

    public record StateTuple(int[] cells, int instructions) {}

    // The cells of that area are numbered from 0
    public int bfs2(String[][] grid, List<String> robotStartCoordinatesList, List<String> shelterCoordinatesList) {
        int robotCount = robotStartCoordinatesList.size();
        int[][][] nextCell = new int[robotCount][][]; // [robot][cell][direction] -> cell after the move
        int[] shelterCells = new int[robotCount];
        int maxCells = 0; // Largest number of cells any robot can reach. To calculate the key for visited states, we need to know the base for each robot's cell index.

        for (int robotIndex = 0; robotIndex < robotCount; robotIndex++) {
            List<String> cells = findReachableCells(grid, robotStartCoordinatesList.get(robotIndex));
            if (cells.size() > maxCells)
                maxCells = cells.size();
            String shelterCoordinates = shelterCoordinatesList.get(robotIndex);
            for (int cellIndex = 0; cellIndex < cells.size(); cellIndex++) {
                if (cells.get(cellIndex).equals(shelterCoordinates))
                    shelterCells[robotIndex] = cellIndex;
            }
            nextCell[robotIndex] = new int[cells.size()][4];
            for (int cell = 0; cell < cells.size(); cell++) {
                String[] parts = cells.get(cell).split(",");
                int row = Integer.parseInt(parts[0]);
                int col = Integer.parseInt(parts[1]);
                nextCell[robotIndex][cell][0] = cellAfterMove(grid, cells, cell, row, col - 1); // Left
                nextCell[robotIndex][cell][1] = cellAfterMove(grid, cells, cell, row + 1, col); // Down
                nextCell[robotIndex][cell][2] = cellAfterMove(grid, cells, cell, row, col + 1); // Right
                nextCell[robotIndex][cell][3] = cellAfterMove(grid, cells, cell, row - 1, col); // Up
            }
        }

        int[] startCells = new int[robotCount]; // Every robot starts at cell 0 of its area
        long shelterKey = toKey(shelterCells, maxCells);

        Deque<StateTuple> Q = new ArrayDeque<>();
        Set<Long> visited = new HashSet<>();
        visited.add(toKey(startCells, maxCells));
        Q.add(new StateTuple(startCells, 0));

        while (!Q.isEmpty()) {
            StateTuple current = Q.remove();
            int[] currentCells = current.cells();
            if (toKey(currentCells, maxCells) == shelterKey) // All robots reached their shelters
                return current.instructions();

            for (int direction = 0; direction < 4; direction++) {
                int[] movedCells = new int[robotCount];
                for (int robot = 0; robot < robotCount; robot++)
                    movedCells[robot] = nextCell[robot][currentCells[robot]][direction];

                long movedKey = toKey(movedCells, maxCells);
                if (!visited.contains(movedKey)) {
                    visited.add(movedKey);
                    Q.add(new StateTuple(movedCells, current.instructions() + 1));
                }
            }
        }

        return 0;
    }

    // BFS from the robot start. The start is cell 0.
    public List<String> findReachableCells(String[][] grid, String startCoordinates) {
        List<String> cells = new ArrayList<>();
        Deque<String> Q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        visited.add(startCoordinates);
        cells.add(startCoordinates);
        Q.add(startCoordinates);

        while (!Q.isEmpty()) {
            String[] parts = Q.remove().split(",");
            int row = Integer.parseInt(parts[0]);
            int col = Integer.parseInt(parts[1]);

            // Left
            boolean isNotWallLeft = isNotWall(grid, row, col - 1);
            if (isNotWallLeft) {
                String leftCoordinates = row + "," + (col - 1);
                if (!visited.contains(leftCoordinates)) {
                    visited.add(leftCoordinates);
                    cells.add(leftCoordinates);
                    Q.add(leftCoordinates);
                }
            }

            // Down
            boolean isNotWallDown = isNotWall(grid, row + 1, col);
            if (isNotWallDown) {
                String downCoordinates = (row + 1) + "," + col;
                if (!visited.contains(downCoordinates)) {
                    visited.add(downCoordinates);
                    cells.add(downCoordinates);
                    Q.add(downCoordinates);
                }
            }

            // Right
            boolean isNotWallRight = isNotWall(grid, row, col + 1);
            if (isNotWallRight) {
                String rightCoordinates = row + "," + (col + 1);
                if (!visited.contains(rightCoordinates)) {
                    visited.add(rightCoordinates);
                    cells.add(rightCoordinates);
                    Q.add(rightCoordinates);
                }
            }

            // Up
            boolean isNotWallUp = isNotWall(grid, row - 1, col);
            if (isNotWallUp) {
                String upCoordinates = (row - 1) + "," + col;
                if (!visited.contains(upCoordinates)) {
                    visited.add(upCoordinates);
                    cells.add(upCoordinates);
                    Q.add(upCoordinates);
                }
            }
        }

        return cells;
    }

    // A robot blocked by a wall stays in its current cell
    public int cellAfterMove(String[][] grid, List<String> cells, int currentCell, int newRow, int newCol) {
        if (!isNotWall(grid, newRow, newCol))
            return currentCell;

        String newCoordinates = newRow + "," + newCol;
        for (int cellIndex = 0; cellIndex < cells.size(); cellIndex++) {
            if (cells.get(cellIndex).equals(newCoordinates))
                return cellIndex;
        }
        return currentCell;
    }

    public boolean isNotWall(String[][] grid, int row, int col) {
        if (row < 0 || row >= grid.length) // Outside the grid
            return false;
        if (col < 0 || col >= grid[row].length) // Outside the grid
            return false;
        if (grid[row][col].equals("#")) // Wall
            return false;
        return true;
    }

    // Turns the cell numbers of all robots into one number, used as key in the visited set.
    public long toKey(int[] cells, int maxCells) {
        long key = 0;
        for (int robot = 0; robot < cells.length; robot++)
            key = key * maxCells + cells[robot];
        return key;
    }
}