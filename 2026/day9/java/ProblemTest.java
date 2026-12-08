import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class ProblemTest {
    @Test
    public void testProblemPart1Test1() {
        Problem problem = new Problem();
        String[] input = {
            "...#..",
            "......",
            "F...F.",
            "L..7..",
            "......",
            "...#.."
        };
        long result = problem.problemPart1(input);
        assertEquals(290521, result);
    }

    @Test
    public void testProblemPart1Test2() {
        Problem problem = new Problem();
        String[] input = {
            "..........",
            ".|.F..|...",
            "..|....-..",
            "...L.F-..J",
            "L...#...-.",
            ".....-...|",
            "..7#L..|..",
            "|.........",
            "..||..-.-.",
            ".........."
        };
        long result = problem.problemPart1(input);
        assertEquals(1853455, result);
    }

    @Test
    public void testProblemPart1Test3() {
        Problem problem = new Problem();
        String[] input = {
            "F-7#F7",
            "L.....",
            "F..JF.",
            "L..7..",
            "F.....",
            "L-J#LJ"
        };
        String[][] grid = new String[input.length][input[0].length()];
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length(); j++) {
                grid[i][j] = String.valueOf(input[i].charAt(j));
            }
        }
        long result = problem.calculateTime(grid);
        assertEquals(290521, result);
    }

    @Test
    public void testProblemPart1Test4() {
        Problem problem = new Problem();
        String[] input = {
            "F7F-.....7",
            "|||F..|L..",
            "..||FJL-..",
            "...LJF-..J",
            "L..7#L..-7",
            "F..JF-.F7|",
            "|F7#L..|||",
            "|||F...JLJ",
            "||||..---7",
            "LJLJL----J"
        };
        String[][] grid = new String[input.length][input[0].length()];
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length(); j++) {
                grid[i][j] = String.valueOf(input[i].charAt(j));
            }
        }
        long result = problem.calculateTime(grid);
        assertEquals(1853455, result);
    }

    @Test
    public void testProblemPart1Test5() {
        Problem problem = new Problem();
        String[] input = {
            "F-7",
            "|#|",
            "L-J"
        };
        String[][] grid = new String[input.length][input[0].length()];
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length(); j++) {
                grid[i][j] = String.valueOf(input[i].charAt(j));
            }
        }
        long result = problem.calculateTime(grid);
        assertEquals(50104, result);
    }

    @Test
    public void testProblemPart1Test6() {
        Problem problem = new Problem();
        String[] input = {
            "...#..",
            "......",
            "F...F.",
            "L..7..",
            "......",
            "...#.."
        };
        String[] result = problem.fillTraces(input);
        assertArrayEquals(new String[] {
            "F-7#F7",
            "L.....",
            "F..JF.",
            "L..7..",
            "F.....",
            "L-J#LJ"
        }, result);
    }

    @Test
    public void testProblemPart1Test7() {
        Problem problem = new Problem();
        String[] input = {
            "..........",
            ".|.F..|...",
            "..|....-..",
            "...L.F-..J",
            "L...#...-.",
            ".....-...|",
            "..7#L..|..",
            "|.........",
            "..||..-.-.",
            "..........",
        };
        String[] result = problem.fillTraces(input);
        assertArrayEquals(new String[] {
            "F7F-.....7",
            "|||F..|L..",
            "..||FJL-..",
            "...LJF-..J",
            "L..7#L..-7",
            "F..JF-.F7|",
            "|F7#L..|||",
            "|||F...JLJ",
            "||||..---7",
            "LJLJL----J"
        }, result);
    }

    @Test
    public void testProblemPart2Part1() {
        Problem problem = new Problem();
        String[] input = {
            "...#..",
            "......",
            "F...F.",
            "L..7..",
            "......",
            "...#.."
        };
        long result = problem.problemPart2(input);
        assertEquals(662985, result);
    }

    @Test
    public void testProblemPart2Part2() {
        Problem problem = new Problem();
        String[] input = {
            "..........",
            ".|.F..|...",
            "..|....-..",
            "...L.F-..J",
            "L...#...-.",
            ".....-...|",
            "..7#L..|..",
            "|.........",
            "..||..-.-.",
            ".........."
        };
        long result = problem.problemPart2(input);
        assertEquals(2663193, result);
    }

    @Test
    public void testProblemPart2Test3() {
        Problem problem = new Problem();
        String[] input = {
            "...#..",
            "......",
            "F...F.",
            "L..7..",
            "......",
            "...#.."
        };
//         "F-7#F7",
//         "L.....",
//         "F..JF.",
//         "L..7..",
//         "F.....",
//         "L-J#LJ"
        String[] result = problem.fillTraces2(input);
        assertArrayEquals(new String[] {
            "F-7#F7",
            "L7|FJ|",
            "FJLJFJ",
            "L7F7L7",
            "FJ|L7|",
            "L-J#LJ"
        }, result);
    }

    @Test
    public void testProblemPart2Test4() {
        Problem problem = new Problem();
        String[] input = {
            "..........",
            ".|.F..|...",
            "..|....-..",
            "...L.F-..J",
            "L...#...-.",
            ".....-...|",
            "..7#L..|..",
            "|.........",
            "..||..-.-.",
            "..........",
        };
//         "F7F-.....7",
//         "|||F..|L..",
//         "..||FJL-..",
//         "...LJF-..J",
//         "L..7#L..-7",
//         "F..JF-.F7|",
//         "|F7#L..|||",
//         "|||F...JLJ",
//         "||||..---7",
//         "LJLJL----J"
        String[] result = problem.fillTraces2(input);
        assertArrayEquals(new String[] {
            "F7F-7F7F-7",
            "|||FJ||L7|",
            "||||FJL-J|",
            "|LJLJF---J",
            "L--7#L---7",
            "F--JF-7F7|",
            "|F7#L7||||",
            "|||F7|LJLJ",
            "|||||L---7",
            "LJLJL----J"
        }, result);
    }
}
