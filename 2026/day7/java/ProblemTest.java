import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1() {
        Problem problem = new Problem();
        String[] input = {
            "A is at 10606,13707",
            "B is +17,-161 from A",
            "C is -91,+60 from D",
            "E is at 10379,13888",
            "G is +0,-0 from H",
            "SHOVEL is between F and C",
            "F is at 9960,13817",
            "D is between E and B"
        };
        String result = problem.problemPart1(input);
        assertEquals("10185,13797", result);
    }

    @Test
    public void testProblemPart2() {
        Problem problem = new Problem();
        String[] input = {
            "A is at 10606,13707",
            "B is +17,-161 from A",
            "C is -91,+60 from D",
            "E is at 10379,13888",
            "G is +0,-0 from H",
            "X is between F and C",
            "F is at 9960,13817",
            "D is between E and B"
        };
        String result = problem.problemPart2(input, "X");
        assertEquals("10185,13797", result);
    }
}
