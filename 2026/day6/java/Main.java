import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        String filePath = "input.txt";
        String[] input = readFile(filePath);

        int resultPart1 = new Problem().problemPart1(input);
        System.out.println("Result Part 1: " + resultPart1);

        String resultPart2 = new Problem().problemPart2(input, "47,30", "29,59", "56,35", 2026);
        System.out.println("Result Part 2: " + resultPart2);
    }

    public static String[] readFile(String filePath) {
        Path path = Path.of(filePath);
        try {
            return Files.lines(path).toArray(String[]::new);
        } catch (Exception e) {
            e.printStackTrace();
            return new String[0];
        }
    }
}
