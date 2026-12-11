import org.junit.Test;
import static org.junit.Assert.assertEquals;

import java.util.Map;

public class ProblemTest {
    String[] mainInput = {
        "Room \"T\":",
        "",
        "92tt9",
        "2929t",
        "TTt2T",
        "ttt29",
        "99t9t",
        "",
        "##.##",
        "##..#",
        "..#..",
        "#...#",
        "##.##",
        "",
        "",
        "Room \"t\":",
        "",
        "t9tt9",
        "9t2tt",
        "t9t9t",
        "tt22t",
        "9tt29",
        "",
        "##.##",
        "##..#",
        "..#..",
        "#..##",
        "##.##",
        "",
        "",
        "Room \"9\":",
        "",
        "92229",
        "ttt9t",
        "t2ttt",
        "t9t29",
        "9tt9t",
        "",
        "##.##",
        "###.#",
        "..#..",
        "#.###",
        "##.##",
        "",
        "",
        "Room \"2\":",
        "",
        "92299",
        "222t2",
        "222t2",
        "9t222",
        "29229",
        "",
        "##.##",
        "#..##",
        "..#..",
        "##..#",
        "##.##"
    };

    @Test
    public void testProblemPart1Test1() {
        Problem problem = new Problem();
        String[] input = mainInput;
        long result = problem.problemPart1(input, 0);
        assertEquals(40, result);
    }

    @Test
    public void testProblemPart1Test2() {
        Problem problem = new Problem();
        String[] input = mainInput;
        long result = problem.problemPart1(input, 8);
        assertEquals(19472200, result);
    }

    @Test
    public void testProblemPart1Test3() {
        Problem problem = new Problem();
        String[] input = {
            "##.##",
            "##..#",
            "..#..",
            "#...#",
            "##.##"
        };
        Map<String, Long>mundaneDoorsShortestPaths = problem.getMundaneDoorsShortestPaths(input);
        long leftRight = mundaneDoorsShortestPaths.get("left:right");
        long rightLeft = mundaneDoorsShortestPaths.get("right:left");
        long upDown = mundaneDoorsShortestPaths.get("up:down");
        long downUp = mundaneDoorsShortestPaths.get("down:up");
        long leftDown = mundaneDoorsShortestPaths.get("left:down");
        long downLeft = mundaneDoorsShortestPaths.get("down:left");
        long rightDown = mundaneDoorsShortestPaths.get("right:down");
        long downRight = mundaneDoorsShortestPaths.get("down:right");
        long upLeft = mundaneDoorsShortestPaths.get("up:left");
        long leftUp = mundaneDoorsShortestPaths.get("left:up");
        long upRight = mundaneDoorsShortestPaths.get("up:right");
        long rightUp = mundaneDoorsShortestPaths.get("right:up");
        assertEquals(6, leftRight);
        assertEquals(6, rightLeft);
        assertEquals(6, upDown);
        assertEquals(6, downUp);
        assertEquals(4, leftDown);
        assertEquals(4, downLeft);
        assertEquals(4, rightDown);
        assertEquals(4, downRight);
        assertEquals(8, upLeft);
        assertEquals(8, leftUp);
        assertEquals(4, upRight);
        assertEquals(4, rightUp);
    }

    // @Test
    // public void testProblemPart2() {
    //     Problem problem = new Problem();
    //     String[] input = {
    //     };
    //     int result = problem.problemPart2(input);
    //     assertEquals(0, result);
    // }
}
