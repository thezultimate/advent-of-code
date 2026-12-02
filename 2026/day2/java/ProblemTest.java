import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1Test1() {
        Problem problem = new Problem();
        String input = "obbvb";
        int result = problem.problemPart1(input);
        assertEquals(16, result);
    }

    @Test
    public void testProblemPart1Test2() {
        Problem problem = new Problem();
        String input = "roygbv";
        int result = problem.problemPart1(input);
        assertEquals(11, result);
    }

    @Test
    public void testProblemPart1Test3() {
        Problem problem = new Problem();
        String input = "vbgyor";
        int result = problem.problemPart1(input);
        assertEquals(30, result);
    }

    @Test
    public void testProblemPart1Test4() {
        Problem problem = new Problem();
        String input = "vvvvvv";
        int result = problem.problemPart1(input);
        assertEquals(35, result);
    }

    @Test
    public void testProblemPart2Test1() {
        Problem problem = new Problem();
        String input = "rybryb";
        int result = problem.problemPart2(input);
        assertEquals(32, result);
    }

    @Test
    public void testProblemPart2Test2() {
        Problem problem = new Problem();
        String input = "vrvbvg";
        int result = problem.problemPart2(input);
        assertEquals(33, result);
    }

    @Test
    public void testProblemPart2Test3() {
        Problem problem = new Problem();
        String input = "groovyyoyo";
        int result = problem.problemPart2(input);
        assertEquals(55, result);
    }

    @Test
    public void testProblemPart2Test4() {
        Problem problem = new Problem();
        String input = "roygbvroygbvroygbv";
        int result = problem.problemPart2(input);
        assertEquals(103, result);
    }
}
