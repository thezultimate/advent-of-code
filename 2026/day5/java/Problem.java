import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Set;
import java.util.List;

public class Problem {
    
    public int problemPart1(String[] input) {
        String line = input[0];
        String[] buttons = line.split(" ");
        Map<String, String> buttonIndexMap = new HashMap<>();
        for (int i = 0; i < buttons.length; i++) {
            buttonIndexMap.put(String.valueOf(i), buttons[i]);
        }

        String indexString = "";
        for (int i = 0; i < buttons.length; i++) {
            indexString += i;
        }

        // Generate 1 digit permutations
        List<String> oneDigitPermutations = new ArrayList<>();
        generatePermutation(indexString, "", 1, oneDigitPermutations);

        // Generate 2 digit permutations
        List<String> twoDigitPermutations = new ArrayList<>();
        generatePermutation(indexString, "", 2, twoDigitPermutations);

        // Generate 3 digit permutations
        List<String> threeDigitPermutations = new ArrayList<>();
        generatePermutation(indexString, "", 3, threeDigitPermutations);

        Map<String, String> digitPermutationsMap = new HashMap<>();

        // Add 1 digit permutations to the map
        for (String permutation : oneDigitPermutations) {
            String initialValue = "0";
            String currentButton = buttonIndexMap.get(permutation);
            String currentResult = pressButton(currentButton, initialValue);
            digitPermutationsMap.put(permutation, currentResult);
        }

        // Add 2 digit permutations to the map
        for (String permutation : twoDigitPermutations) {
            String firstDigit = permutation.substring(0, 1);
            String secondDigit = permutation.substring(1, 2);
            String initialValue = digitPermutationsMap.get(firstDigit);
            String currentButton = buttonIndexMap.get(secondDigit);
            String currentResult = pressButton(currentButton, initialValue);
            digitPermutationsMap.put(permutation, currentResult);
        }

        // Add 3 digit permutations to the map
        for (String permutation : threeDigitPermutations) {
            String firstDigit = permutation.substring(0, 1);
            String secondDigit = permutation.substring(1, 2);
            String thirdDigit = permutation.substring(2, 3);
            String initialValue = digitPermutationsMap.get(firstDigit + secondDigit);
            String currentButton = buttonIndexMap.get(thirdDigit);
            String currentResult = pressButton(currentButton, initialValue);
            digitPermutationsMap.put(permutation, currentResult);
        }

        int sum = 0;
        Set<String> values = new HashSet<>();
        values.addAll(digitPermutationsMap.values());

        for (String value : values) {
            sum += Integer.parseInt(value);
        }

        return sum;
    }

    private String pressButton(String currentButton, String initialValue) {
        if (initialValue.length() > 4)
            return initialValue;

        currentButton = currentButton.replaceAll("[\\[\\]]", "");

        // First rule [A]
        if (currentButton.length() == 1) {
            if (initialValue.equals("0")) {
                return currentButton;
            } else {
                String newValue = initialValue + currentButton;
                if (newValue.length() > 4)
                    return initialValue;
                return newValue;
            }
        }

        // Second rule [*A]
        if (currentButton.contains("*")) {
            currentButton = currentButton.replace("*", "");
            int operand = Integer.parseInt(currentButton);
            int multipliedValue = operand * Integer.parseInt(initialValue);
            String newValue = String.valueOf(multipliedValue);
            if (newValue.length() > 4)
                return initialValue;
            return newValue;
        }

        // Third rule [/A]
        if (currentButton.contains("/")) {
            currentButton = currentButton.replace("/", "");
            int operand = Integer.parseInt(currentButton);
            int dividedValue = Integer.parseInt(initialValue) / operand;
            return String.valueOf(dividedValue);
        }

        // Fourth rule [A->B]
        if (currentButton.contains("->")) {
            String[] parts = currentButton.split("->");
            if (parts.length == 2 && initialValue.contains(parts[0])) {
                String changedValue = initialValue.replace(parts[0], parts[1]);
                return changedValue;
            }
        }

        // Fifth rule [oct]
        if (currentButton.contains("oct")) {
            String octalValue = Integer.toOctalString(Integer.parseInt(initialValue));
            if (octalValue.length() > 4)
                return initialValue;
            return octalValue;
        }

        // Sixth rule [bksp]
        if (currentButton.contains("bksp")) {
            if (initialValue.length() == 1) {
                return "0";
            }
            return initialValue.substring(0, initialValue.length() - 1);
        }

        return initialValue;
    }

    // Permutation with replacement
    public String[] generatePermutation(String chars, String current, int length, List<String> result) {
        // Terminating case
        if (current.length() == length) {
            result.add(current);
            return result.toArray(new String[0]);
        }

        // Recursive case
        for (int i = 0; i < chars.length(); i++) {
            generatePermutation(chars, current + chars.charAt(i), length, result);
        }
        return result.toArray(new String[0]);
    }

    public int problemPart2(String[] input) {
        // Permutation doesn't scale. Use BFS.

        String line = input[0];
        String[] buttons = line.split(" ");
        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        Set<String> result = new HashSet<>();

        queue.add("0");
        visited.add("0");

        while (!queue.isEmpty()) {
            String currentValue = queue.remove();
            for (int i = 0; i < buttons.length; i++) {
                String nextValue = pressButton(buttons[i], currentValue);
                result.add(nextValue);
                if (!visited.contains(nextValue)) {
                    visited.add(nextValue);
                    queue.add(nextValue);
                }
            }
        }

        int sum = 0;
        for (String value : result) {
            sum += Integer.parseInt(value);
        }

        return sum;
    }
}