import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1Test1() {
        Problem problem = new Problem();
        String[] input = {
            "rgbrgbrgbr",
            "?rv",
            "o??v???y",
            "??bg?v??",
            "??b?????",
            "???"
        };
        int result = problem.problemPart1(input);
        assertEquals(16, result);
    }

    @Test
    public void testProblemPart1Test2() {
        Problem problem = new Problem();
        String input = "rgbrgbrgbr";
        int result = problem.getMinInstructions(input);
        assertEquals(3, result);
    }

    @Test
    public void testProblemPart1Test3() {
        Problem problem = new Problem();
        String input = "?rv";
        int result = problem.getMinInstructions(input);
        assertEquals(2, result);
    }

    @Test
    public void testProblemPart1Test4() {
        Problem problem = new Problem();
        String input = "o??v???y";
        int result = problem.getMinInstructions(input);
        assertEquals(5, result);
    }

    @Test
    public void testProblemPart1Test5() {
        Problem problem = new Problem();
        String input = "??bg?v??";
        int result = problem.getMinInstructions(input);
        assertEquals(4, result);
    }

    @Test
    public void testProblemPart1Test6() {
        Problem problem = new Problem();
        String input = "??b?????";
        int result = problem.getMinInstructions(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart1Test7() {
        Problem problem = new Problem();
        String input = "???";
        int result = problem.getMinInstructions(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart2Test1() {
        Problem problem = new Problem();
        String input = "rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r";
        int result = problem.problemPart2(new String[]{input});
        assertEquals(16, result);
    }

    @Test
    public void testProblemPart2Test2() {
        Problem problem = new Problem();
        String input = "rgbrgbrgbr";
        int result = problem.getMinInstructions2(input);
        assertEquals(3, result);
    }

    @Test
    public void testProblemPart2Test3() {
        Problem problem = new Problem();
        String input = "?rv";
        int result = problem.getMinInstructions2(input);
        assertEquals(2, result);
    }

    @Test
    public void testProblemPart2Test4() {
        Problem problem = new Problem();
        String input = "o??v???y";
        int result = problem.getMinInstructions(input);
        assertEquals(5, result);
    }

    @Test
    public void testProblemPart2Test5() {
        Problem problem = new Problem();
        String input = "??bg?v??";
        int result = problem.getMinInstructions2(input);
        assertEquals(4, result);
    }

    @Test
    public void testProblemPart2Test6() {
        Problem problem = new Problem();
        String input = "??b?????";
        int result = problem.getMinInstructions2(input);
        assertEquals(1, result);
    }

    @Test
    public void testProblemPart2Test7() {
        Problem problem = new Problem();
        String input = "???";
        int result = problem.getMinInstructions2(input);
        assertEquals(1, result);
    }

}
