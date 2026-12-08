import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        String filePath = "input.txt";
        String[] input = readFile(filePath);

        long resultPart1 = new Problem().problemPart1(input);
        System.out.println("Result Part 1: " + resultPart1);

        long resultPart2 = new Problem().problemPart2(input);
        System.out.println("Result Part 2: " + resultPart2);
    }

    public static String[] readFile(String filePath) throws IOException {
        return Files.readAllLines(Path.of(filePath)).toArray(String[]::new);
    }
}
