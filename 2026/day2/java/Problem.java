import java.util.Map;

public class Problem {
    
    public int problemPart1(String input) {
        int totalDistance = 0;
        char start = 'r';

        for (char c : input.toCharArray()) {
            char next = c;
            totalDistance += getDistance(start, next);
            start = next;
        }

        return totalDistance;
    }

    private int getDistance(char start, char next) {
        if (start == next) return 6;
        if (start == 'r') {
            if (next == 'o') return 1;
            if (next == 'y') return 2;
            if (next == 'g') return 3;
            if (next == 'b') return 4;
            if (next == 'v') return 5;
        }
        if (start == 'o') {
            if (next == 'y') return 1;
            if (next == 'g') return 2;
            if (next == 'b') return 3;
            if (next == 'v') return 4;
            if (next == 'r') return 5;
        }
        if (start == 'y') {
            if (next == 'g') return 1;
            if (next == 'b') return 2;
            if (next == 'v') return 3;
            if (next == 'r') return 4;
            if (next == 'o') return 5;
        }
        if (start == 'g') {
            if (next == 'b') return 1;
            if (next == 'v') return 2;
            if (next == 'r') return 3;
            if (next == 'o') return 4;
            if (next == 'y') return 5;
        }
        if (start == 'b') {
            if (next == 'v') return 1;
            if (next == 'r') return 2;
            if (next == 'o') return 3;
            if (next == 'y') return 4;
            if (next == 'g') return 5;
        }
        if (start == 'v') {
            if (next == 'r') return 1;
            if (next == 'o') return 2;
            if (next == 'y') return 3;
            if (next == 'g') return 4;
            if (next == 'b') return 5;
        }
        
        return 0;
    }

    public int problemPart2(String input) {
        int totalDistance = 0;
        Map<Character, Integer> waypointCount = new java.util.HashMap<>();

        for (char c : input.toCharArray())
            waypointCount.put(c, waypointCount.getOrDefault(c, 0) + 1);

        String newInput = "";

        if (waypointCount.containsKey('r'))
            newInput += "r".repeat(waypointCount.get('r'));
        if (waypointCount.containsKey('v'))
            newInput += "v".repeat(waypointCount.get('v'));
        if (waypointCount.containsKey('b'))
            newInput += "b".repeat(waypointCount.get('b'));
        if (waypointCount.containsKey('g'))
            newInput += "g".repeat(waypointCount.get('g'));
        if (waypointCount.containsKey('y'))
            newInput += "y".repeat(waypointCount.get('y'));
        if (waypointCount.containsKey('o'))
            newInput += "o".repeat(waypointCount.get('o'));
        
        totalDistance = this.problemPart1(newInput);

        return totalDistance;
    }
}