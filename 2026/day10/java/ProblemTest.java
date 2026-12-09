import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1Test1() {
        Problem problem = new Problem();
        String[] input = {
            "###################",
            "#@#...#@....#@....#",
            "#.#.#.#.###.#.#####",
            "#...#.#.#.#.#.#...#",
            "#.#####.#.#.#.#.#.#",
            "#....S#...#S#...#S#",
            "###################",
            "",
            "#########################",
            "#@..#.#@....#@..#.#@....#",
            "#.###.#.#####.#.#.#####.#",
            "#.....#.#...#.#.#.#.#...#",
            "#####.#.#.###.###.#.#.###",
            "#....S#....S#....S#....S#",
            "#########################",
            "",
            "#########################",
            "#@..#...#@....#.#@......#",
            "#.#.#.#.#.#####.#.#.#####",
            "#.#...#.#.#.....#.#.....#",
            "#.#######.#.###.#.#####.#",
            "#...#...#.#...#.#.#...#.#",
            "#.#.#.###.###.#.#.###.#.#",
            "#.#....S#.....#S#...#..S#",
            "#########################"
        };
        long result = problem.problemPart1(input);
        assertEquals(48384, result);
    }

    @Test
    public void testProblemPart1Test2() {
        Problem problem = new Problem();
        String[] input = {
            "###################",
            "#@#...#@....#@....#",
            "#.#.#.#.###.#.#####",
            "#...#.#.#.#.#.#...#",
            "#.#####.#.#.#.#.#.#",
            "#....S#...#S#...#S#",
            "###################"
        };
        String[][] grid = new String[input.length][];
        for (int i = 0; i < input.length; i++)
            grid[i] = input[i].split("");
        int result = problem.getFewestInstructions(grid);
        assertEquals(28, result);
    }

    @Test
    public void testProblemPart1Test3() {
        Problem problem = new Problem();
        String[] input = {
            "#########################",
            "#@..#.#@....#@..#.#@....#",
            "#.###.#.#####.#.#.#####.#",
            "#.....#.#...#.#.#.#.#...#",
            "#####.#.#.###.###.#.#.###",
            "#....S#....S#....S#....S#",
            "#########################"
        };
        String[][] grid = new String[input.length][];
        for (int i = 0; i < input.length; i++)
            grid[i] = input[i].split("");
        int result = problem.getFewestInstructions(grid);
        assertEquals(36, result);
    }

    @Test
    public void testProblemPart1Test4() {
        Problem problem = new Problem();
        String[] input = {
            "#########################",
            "#@..#...#@....#.#@......#",
            "#.#.#.#.#.#####.#.#.#####",
            "#.#...#.#.#.....#.#.....#",
            "#.#######.#.###.#.#####.#",
            "#...#...#.#...#.#.#...#.#",
            "#.#.#.###.###.#.#.###.#.#",
            "#.#....S#.....#S#...#..S#",
            "#########################"
        };
        String[][] grid = new String[input.length][];
        for (int i = 0; i < input.length; i++)
            grid[i] = input[i].split("");
        int result = problem.getFewestInstructions(grid);
        assertEquals(48, result);
    }

    @Test
    public void testProblemPart2Test1() {
        Problem problem = new Problem();
        String[] input = {
            "###################",
            "#@#...#@....#@....#",
            "#.#.#.#.###.#.#####",
            "#...#.#.#.#.#.#...#",
            "#.#####.#.#.#.#.#.#",
            "#....S#...#S#...#S#",
            "###################",
            "",
            "#########################",
            "#@..#.#@....#@..#.#@....#",
            "#.###.#.#####.#.#.#####.#",
            "#.....#.#...#.#.#.#.#...#",
            "#####.#.#.###.###.#.#.###",
            "#....S#....S#....S#....S#",
            "#########################",
            "",
            "#########################",
            "#@..#...#@....#.#@......#",
            "#.#.#.#.#.#####.#.#.#####",
            "#.#...#.#.#.....#.#.....#",
            "#.#######.#.###.#.#####.#",
            "#...#...#.#...#.#.#...#.#",
            "#.#.#.###.###.#.#.###.#.#",
            "#.#....S#.....#S#...#..S#",
            "#########################"
        };
        long result = problem.problemPart2(input);
        assertEquals(21 * 16 * 34, result);
    }

    @Test
    public void testProblemPart2Test2() {
        Problem problem = new Problem();
        String[] input = {
            "###################",
            "#@#...#@....#@....#",
            "#.#.#.#.###.#.#####",
            "#...#.#.#.#.#.#...#",
            "#.#####.#.#.#.#.#.#",
            "#....S#...#S#...#S#",
            "###################"
        };
        String[][] grid = new String[input.length][];
        for (int i = 0; i < input.length; i++)
            grid[i] = input[i].split("");
        int result = problem.getFewestInstructions2(grid);
        assertEquals(21, result);
    }

    @Test
    public void testProblemPart2Test3() {
        Problem problem = new Problem();
        String[] input = {
            "#########################",
            "#@..#.#@....#@..#.#@....#",
            "#.###.#.#####.#.#.#####.#",
            "#.....#.#...#.#.#.#.#...#",
            "#####.#.#.###.###.#.#.###",
            "#....S#....S#....S#....S#",
            "#########################"
        };
        String[][] grid = new String[input.length][];
        for (int i = 0; i < input.length; i++)
            grid[i] = input[i].split("");
        int result = problem.getFewestInstructions2(grid);
        assertEquals(16, result);
    }

    @Test
    public void testProblemPart2Test4() {
        Problem problem = new Problem();
        String[] input = {
            "#########################",
            "#@..#...#@....#.#@......#",
            "#.#.#.#.#.#####.#.#.#####",
            "#.#...#.#.#.....#.#.....#",
            "#.#######.#.###.#.#####.#",
            "#...#...#.#...#.#.#...#.#",
            "#.#.#.###.###.#.#.###.#.#",
            "#.#....S#.....#S#...#..S#",
            "#########################"
        };
        String[][] grid = new String[input.length][];
        for (int i = 0; i < input.length; i++)
            grid[i] = input[i].split("");
        int result = problem.getFewestInstructions2(grid);
        assertEquals(34, result);
    }
}
