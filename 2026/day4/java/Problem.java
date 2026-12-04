import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Problem {
    
    public int problemPart1(String[] input) {
        int totalInstructions = 0;

        for (String s : input) {
            int currentInstructions = getMinInstructions(s);
            totalInstructions += currentInstructions;
        }

        return totalInstructions;
    }

    public int getMinInstructions(String input) {
        Set<Character> chars = new HashSet<>();
        for (char c : input.toCharArray()) {
            if (c != '?')
                chars.add(c);
        }

        if (chars.isEmpty()) // All question marks
            return 1;

        char[] charsArray = new char[chars.size()];
        int i = 0;
        for (Character c : chars) {
            charsArray[i++] = c;
        }

        List<String> generatedStrings = generateAll(charsArray, input.length());

        int minInstructions = Integer.MAX_VALUE;
        for (String s : generatedStrings) {
            boolean match = true;
            for (int j = 0; j < input.length(); j++) {
                if (input.charAt(j) != '?' && input.charAt(j) != s.charAt(j)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                String minRepeatingSubsctring = getMinRepeatingSubstring(s);
                if (minRepeatingSubsctring.length() < minInstructions)
                    minInstructions = minRepeatingSubsctring.length();
            }
        }

        return minInstructions;
    }

    public List<String> generateAll(char[] chars, int m) {
        List<String> result = new ArrayList<>();
        backtrack(chars, m, new StringBuilder(), result);
        return result;
    }

    private void backtrack(char[] chars, int m, StringBuilder current, List<String> result) {
        // Terminating case
        if (current.length() == m) {
            result.add(current.toString());
            return;
        }

        // Recursive case
        for (char c : chars) {
            current.append(c);
            backtrack(chars, m, current, result);
            current.deleteCharAt(current.length() - 1); // Backtrack
        }
    }

    // Check repeating substring
    public String getMinRepeatingSubstring(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }

        int n = s.length();
        int[] lps = new int[n];
        int len = 0;
        int i = 1;

        while (i < n) {
            if (s.charAt(i) == s.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        int periodLength = n - lps[n - 1];
        return s.substring(0, periodLength);
    }
    
    public int problemPart2(String[] input) {
        String combinedInput = "";

        for (String s : input) {
            combinedInput += s;
        }

        int minInstructions = getMinInstructions2(combinedInput);
        return minInstructions;
    }

    public int getMinInstructions2(String input) {
        for (int possibleLength = 1; possibleLength <= input.length(); possibleLength++) {
            char[] possiblePattern = new char[possibleLength];
            Arrays.fill(possiblePattern, '?');
            boolean isValid = true;
            for (int index = 0; index < input.length(); index++) {
                char c = input.charAt(index);
                if (c == '?') continue;
                int index2 = index % possibleLength;
                if (possiblePattern[index2] == '?') {
                    possiblePattern[index2] = c;
                    continue;
                }
                if (possiblePattern[index2] != c) {
                    isValid = false;
                    break;
                }
            }
            if (isValid) {
                return possibleLength;
            }
        }

        return input.length();
    }
}