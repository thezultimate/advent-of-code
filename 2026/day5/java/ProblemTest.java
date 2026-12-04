import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1Test1() {
        Problem problem = new Problem();
        String[] input = {
            "[9] [*9] [/2] [1->9] [oct] [bksp]"
        };
        int result = problem.problemPart1(input);
        assertEquals(4268, result);
    }

    @Test
    public void testProblemPart2() {
        Problem problem = new Problem();
        String[] input = {
            "[9] [*9] [/2] [1->9] [oct] [bksp]"
        };
        int result = problem.problemPart2(input);
        assertEquals(35332647, result);
    }
}
