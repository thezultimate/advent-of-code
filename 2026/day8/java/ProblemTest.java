import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1() {
        Problem problem = new Problem();
        String[] input = {
            "Seed: abcde",
            "Password start: 60",
            "Password length: 8"
        };
        String result = problem.problemPart1(input);
        assertEquals("dceacbed", result);
    }

    @Test
    public void testProblemPart2() {
        Problem problem = new Problem();
        String[] input = {
            "Seed: abcde",
            "Password start: 60",
            "Password length: 8"
        };
        String result = problem.problemPart2(input);
        assertEquals("edebcaac", result);
    }
}
