import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1Test1() {
        Problem problem = new Problem();
        String[] input = {
            "7-8",
            "6-9,8",
            "1-4,6",
            "5-7,6,2",
            "9-2,4",
            "3-1",
            "8-3"
        };
        int result = problem.problemPart1(input);
        assertEquals(6, result);
    }

    @Test
    public void testProblemPart1Test2() {
        Problem problem = new Problem();
        String[] input = {
            "7-8",
            "6-9,8",
            "1-4,6",
            "5-7,6,2",
            "9-2,4",
            "3-1",
            "8-3",
            "2-10",
            "5-11",
            "7-12,15",
            "8-14",
            "3-13",
            "12-16,11",
            "10-17,11",
            "11-18,10,12",
            "12-19",
            "16-20,24",
            "13-21,14",
            "14-22,13,15",
            "15-23,14,16",
            "16-24,15",
            "24-25",
            "17-18",
            "18-17,19",
            "19-18,20",
            "20-19,25",
            "21-22",
            "22-21,23",
            "23-22,24",
            "24-23",
            "25-20"
        };
        int result = problem.problemPart1(input);
        assertEquals(7, result);
    }

    @Test
    public void testProblemPart2Test1() {
        Problem problem = new Problem();
        String[] input = {
            "7-8",
            "6-9,8",
            "1-4,6",
            "5-7,6,2",
            "9-2,4",
            "3-1",
            "8-3"
        };
        String oneCoordinate = "11,20";
        String twoCoordinate = "10,22";
        String threeCoordinate = "12,20";
        int lightID = 7;
        String result = problem.problemPart2(input, oneCoordinate, twoCoordinate, threeCoordinate, lightID);
        assertEquals("12,22", result);
    }

    @Test
    public void testProblemPart2Test2() {
        Problem problem = new Problem();
        String[] input = {
            "7-8",
            "6-9,8",
            "1-4,6",
            "5-7,6,2",
            "9-2,4",
            "3-1",
            "8-3",
            "2-10",
            "5-11",
            "7-12,15",
            "8-14",
            "3-13",
            "12-16,11",
            "10-17,11",
            "11-18,10,12",
            "12-19",
            "16-20,24",
            "13-21,14",
            "14-22,13,15",
            "15-23,14,16",
            "16-24,15",
            "24-25",
            "17-18",
            "18-17,19",
            "19-18,20",
            "20-19,25",
            "21-22",
            "22-21,23",
            "23-22,24",
            "24-23",
            "25-20"
        };
        String oneCoordinate = "11,20";
        String twoCoordinate = "10,22";
        String threeCoordinate = "12,20";
        int lightID = 7;
        String result = problem.problemPart2(input, oneCoordinate, twoCoordinate, threeCoordinate, lightID);
        assertEquals("12,22", result);
    }
}
