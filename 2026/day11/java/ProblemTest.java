import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1() {
        Problem problem = new Problem();
        String[] input = {
            "acc = acc + 48 if acc < 460",
            "acc = 1538 - acc",
            "acc = 2109 - acc if acc > 1055",
            "acc = acc + 513",
            "acc = acc + -8 if acc > 1554",
            "acc = 3937 - acc",
            "acc = 4773 - acc if acc > 2385",
            "acc = acc + 1 if acc > 2380",
            "acc = 4765 - acc if acc < 2382",
            "acc = acc + -1 if acc < 2384",
            "acc = 4769 - acc if acc < 2385",
            "acc = acc + -359"
        };
        long result = problem.problemPart1(input, 2026);
        assertEquals(3545, result);
    }

    @Test
    public void testProblemPart2() {
        Problem problem = new Problem();
        String[] input = {
            "acc = acc + 48 if acc < 460",
            "acc = 1538 - acc",
            "acc = 2109 - acc if acc > 1055",
            "acc = acc + 513",
            "acc = acc + -8 if acc > 1554",
            "acc = 3937 - acc",
            "acc = 4773 - acc if acc > 2385",
            "acc = acc + 1 if acc > 2380",
            "acc = 4765 - acc if acc < 2382",
            "acc = acc + -1 if acc < 2384",
            "acc = 4769 - acc if acc < 2385",
            "acc = acc + -359"
        };
        long result = problem.problemPart2(input, 2026);
        assertEquals(40, result);
    }

}
