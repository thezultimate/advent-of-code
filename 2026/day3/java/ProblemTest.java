import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1Test1() {
        Problem problem = new Problem();
        String[] input = {
            "#...#",
            ".....",
            ".....",
            ".....",
            "#...#"
        };
        int result = problem.problemPart1(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart1Test2() {
        Problem problem = new Problem();
        String[] input = {
            ".#..#",
            ".....",
            ".....",
            ".#..#",
            "....."
        };
        int result = problem.problemPart1(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart1Test3() {
        Problem problem = new Problem();
        String[] input = {
            ".....",
            ".....",
            ".##..",
            ".##..",
            "....."
        };
        int result = problem.problemPart1(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart1Test4() {
        Problem problem = new Problem();
        String[] input = {
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#"
        };
        int result = problem.problemPart1(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart1Test5() {
        Problem problem = new Problem();
        String[] input = {
            "#..#",
            ".##.",
            ".##.",
            "#..#"
        };
        int result = problem.problemPart1(input);
        assertEquals(2, result);
    }

    @Test
    public void testProblemPart1Test6() {
        Problem problem = new Problem();
        String[] input = {
            "#...#",
            ".....",
            "..#.#",
            ".....",
            "#.#.#"
        };
        int result = problem.problemPart1(input);
        assertEquals(2, result);
    }

    @Test
    public void testProblemPart1Test7() {
        Problem problem = new Problem();
        String[] input = {
            "#...#..",
            ".......",
            "..#...#",
            ".......",
            "#...#..",
            ".......",
            "..#...#"
        };
        int result = problem.problemPart1(input);
        assertEquals(2, result);
    }

    @Test
    public void testProblemPart1Test8() {
        Problem problem = new Problem();
        String[] input = {
            ".##..",
            ".##.#",
            ".....",
            "#.##.",
            "..##."
        };
        int result = problem.problemPart1(input);
        assertEquals(2, result);
    }

    @Test
    public void testProblemPart1Test9() {
        Problem problem = new Problem();
        String[] input = {
            "#.#.#",
            ".....",
            "#.#.#",
            ".....",
            "#.#.#"
        };
        int result = problem.problemPart1(input);
        assertEquals(5, result);
    }

    @Test
    public void testProblemPart1Test10() {
        Problem problem = new Problem();
        String[] input = {
            "#####",
            "#####",
            "#####",
            "#####",
            "#####"
        };
        int result = problem.problemPart1(input);
        assertEquals(30, result);
    }

    @Test
    public void testProblemPart2Test1() {
        Problem problem = new Problem();
        String[] input = {
            "#...#",
            ".....",
            ".....",
            ".....",
            "#...#"
        };
        int result = problem.problemPart2(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart2Test2() {
        Problem problem = new Problem();
        String[] input = {
            ".#...",
            "....#",
            ".....",
            "#....",
            "...#."
        };
        int result = problem.problemPart2(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart2Test3() {
        Problem problem = new Problem();
        String[] input = {
            "..#..",
            ".....",
            "#...#",
            ".....",
            "..#.."
        };
        int result = problem.problemPart2(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart2Test4() {
        Problem problem = new Problem();
        String[] input = {
            "....#..",
            ".......",
            "#......",
            ".......",
            "......#",
            ".......",
            "..#...."
        };
        int result = problem.problemPart2(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart2Test5() {
        Problem problem = new Problem();
        String[] input = {
            "#..#..#",
            ".......",
            ".......",
            "#..#..#",
            ".......",
            ".......",
            "#..#..#"
        };
        int result = problem.problemPart2(input);
        assertEquals(6, result);
    }

    @Test
    public void testProblemPart2Test6() {
        Problem problem = new Problem();
        String[] input = {
            "..#....",
            "....#..",
            ".#....#",
            "...#...",
            "#....#.",
            "..#....",
            "....#.."
        };
        int result = problem.problemPart2(input);
        assertEquals(6, result);
    }

    @Test
    public void testProblemPart2Test7() {
        Problem problem = new Problem();
        String[] input = {
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#"
        };
        int result = problem.problemPart2(input);
        assertEquals(5, result);
    }

    @Test
    public void testProblemPart2Test8() {
        Problem problem = new Problem();
        String[] input = {
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######"
        };
        int result = problem.problemPart2(input);
        assertEquals(196, result);
    }
}
