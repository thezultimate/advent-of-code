import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1() {
        Problem problem = new Problem();
        String[] input = {
            "57",
            "57",
            "55",
            "57",
            "76",
            "78",
            "57",
            "45",
            "43",
            "78",
            "43",
            "76",
            "43",
            "78",
            "57",
            "45",
            "57",
            "76",
            "43",
            "43",
            "76"
        };
        int result = problem.problemPart1(input);
        assertEquals(186276, result);
    }

    @Test
    public void testProblemPart2() {
        Problem problem = new Problem();
        String[] input = {
            "57",
            "57",
            "55",
            "57",
            "76",
            "78",
            "57",
            "45",
            "43",
            "78",
            "43",
            "76",
            "43",
            "78",
            "57",
            "45",
            "57",
            "76",
            "43",
            "43",
            "76"
        };
        int result = problem.problemPart2(input);
        assertEquals(193050, result);
    }
}
