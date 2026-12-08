import java.util.HashSet;
import java.util.Set;

public class Problem {
    
    public String problemPart1(String[] input) {
        String seed = input[0].split(": ")[1];
        int passwordStart = Integer.parseInt(input[1].split(": ")[1]);
        int passwordLength = Integer.parseInt(input[2].split(": ")[1]);
        int requiredStringLength = passwordStart + passwordLength;

        int step = 1;
        while (seed.length() < requiredStringLength) {
            String stringExtension = "";
            int endIndex = step - 1;
            int startIndex = endIndex + step - 1;
            for (int i = startIndex; i >= endIndex; i--) {
                stringExtension += seed.charAt(i);
            }
            seed += stringExtension;
            step++;
        }

        String password = seed.substring(passwordStart-1, passwordStart-1 + passwordLength);

        return password;
    }

    public String problemPart2(String[] input) {
        // Can't generate 100000000000000-sized string. Jump from each character index backwards to the seed index that generates it.
        String seed = input[0].split(": ")[1];
        long passwordStart = Integer.parseInt(input[1].split(": ")[1]) + 100000000000000L;
        int passwordLength = Integer.parseInt(input[2].split(": ")[1]);
        long requiredStringLength = passwordStart + passwordLength;

        String password = "";
        for (long i = passwordStart-1; i < requiredStringLength-1; i++) {
            String seedCharacter = getSeedCharacter(seed, i);
            password += seedCharacter;
        }

        return password;
    }
    
    private String getSeedCharacter(String seed, long index) {
        // abcde a cb edc caed ebcae cdebca accdebc deaccdeb bedeaccde acbedeaccd ceacbedeacc
        while (index >= seed.length()) {
            // Get generate group of the index
            long prevGeneratedCharLength = index - seed.length();
            long generateGroup = 1;
            while (prevGeneratedCharLength >= generateGroup) {
                prevGeneratedCharLength -= generateGroup;
                generateGroup += 1;
            }

            long arithmeticSeriesBeforeGroup =  (generateGroup - 1) * (1 + (generateGroup - 1)) / 2; // Can be either n(1+(n-1))/2 or n(n-1)/2
            long groupStartIndex = seed.length() + arithmeticSeriesBeforeGroup;
            long indexOffset = index - groupStartIndex;

            // Jump to the source index that generates the character at the current index
            long leftMostSourceIndex = generateGroup - 1;
            long firstSourceIndex = leftMostSourceIndex + (generateGroup - 1);
            index = firstSourceIndex - indexOffset;
        }

        return String.valueOf(seed.charAt((int) index));
    }
}