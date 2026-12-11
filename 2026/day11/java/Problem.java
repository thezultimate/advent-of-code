import java.util.HashMap;
import java.util.Map;

public class Problem {
    
    public long problemPart1(String[] input, long itemNumber) {
        for (String line : input) {
            if (line.contains("if")) {
                String ifParts[] = line.split(" if ");
                String instruction = ifParts[0].split(" = ")[1];
                String condition = ifParts[1];
                String conditionSign = condition.contains("<") ? "<" : ">";
                String[] conditionParts = condition.split(conditionSign);
                long conditionValue = Long.parseLong(conditionParts[1].trim());
                String instructionSign = instruction.contains("+") ? "+" : "-";
                String[] instructionParts = instructionSign == "+" ? instruction.split("\\+") : instruction.split(" - ");
                long instructionValue = instructionSign.equals("+") ? Long.parseLong(instructionParts[1].trim()) : Long.parseLong(instructionParts[0].trim());
                if (conditionSign.equals("<") && itemNumber < conditionValue) {
                    if (instructionSign.equals("+"))
                        itemNumber += instructionValue;
                    else
                        itemNumber = instructionValue - itemNumber;
                }
                if (conditionSign.equals(">") && itemNumber > conditionValue) {
                    if (instructionSign.equals("+"))
                        itemNumber += instructionValue;
                    else
                        itemNumber = instructionValue - itemNumber;
                }
            } else {
                String instruction = line.split(" = ")[1];
                String instructionSign = instruction.contains("+") ? "+" : "-";
                String[] instructionParts = instructionSign == "+" ? instruction.split("\\+") : instruction.split(" - ");
                long instructionValue = instructionSign.equals("+") ? Long.parseLong(instructionParts[1].trim()) : Long.parseLong(instructionParts[0].trim());
                if (instructionSign.equals("+"))
                    itemNumber += instructionValue;
                else
                    itemNumber = instructionValue - itemNumber;
            }
        }

        return itemNumber;
    }

    public long problemPart2(String[] input, long itemNumber) {
        // Tried using DFS with memoization, worked fine for the examples, didn't scale for the actual input

        Map<String, Long> ranges = new HashMap<>();
        ranges.put(Long.MIN_VALUE + ":" + Long.MAX_VALUE, 1L);

        // Iterate through input line by line
        for (String line : input) {
            if (line.contains("if")) {
                String ifParts[] = line.split(" if ");
                String instruction = ifParts[0].split(" = ")[1];
                String condition = ifParts[1];
                String conditionSign = condition.contains("<") ? "<" : ">";
                String[] conditionParts = condition.split(conditionSign);
                long conditionValue = Long.parseLong(conditionParts[1].trim());
                String instructionSign = instruction.contains("+") ? "+" : "-";
                String[] instructionParts = instructionSign == "+" ? instruction.split("\\+") : instruction.split(" - ");
                long instructionValue = instructionSign.equals("+") ? Long.parseLong(instructionParts[1].trim()) : Long.parseLong(instructionParts[0].trim());
                ranges = processInstruction(ranges, conditionSign, conditionValue, instructionSign, instructionValue);
            }
            if (!line.contains("if")) {
                String instruction = line.split(" = ")[1];
                String instructionSign = instruction.contains("+") ? "+" : "-";
                String[] instructionParts = instructionSign == "+" ? instruction.split("\\+") : instruction.split(" - ");
                long instructionValue = instructionSign.equals("+") ? Long.parseLong(instructionParts[1].trim()) : Long.parseLong(instructionParts[0].trim());
                ranges = processInstruction(ranges, "", 0, instructionSign, instructionValue);
            }
        }

        long result = ranges.get(itemNumber + ":" + itemNumber);
        
        return result;
    }

    public Map<String, Long> processInstruction(Map<String, Long> ranges, String conditionSign, long conditionValue, String instructionSign, long instructionValue) {
        Map<Long, Long> changes = new HashMap<>();

        for (Map.Entry<String, Long> range : ranges.entrySet()) {
            String[] bounds = range.getKey().split(":");
            long low = Long.parseLong(bounds[0]);
            long high = Long.parseLong(bounds[1]);
            long count = range.getValue();

            // Record the unchanged piece and keep the piece that moves.
            if (conditionSign.equals("<")) {
                if (high >= conditionValue)
                    addRange(changes, Math.max(low, conditionValue), high, count); // Range part that doesn't apply the instruction
                if (low >= conditionValue)
                    continue; // No range part applies the instruction
                high = Math.min(high, conditionValue - 1);
            } else if (conditionSign.equals(">")) {
                if (low <= conditionValue)
                    addRange(changes, low, Math.min(high, conditionValue), count); // Range part that doesn't apply the instruction 
                if (high <= conditionValue)
                    continue; // No range part applies the instruction
                low = Math.max(low, conditionValue + 1);
            }

            // Range part that applies the instruction
            long newLow;
            long newHigh;
            if (instructionSign.equals("+")) {
                newLow = low + instructionValue;
                newHigh = high + instructionValue;
            } else {
                newLow = instructionValue - high;
                newHigh = instructionValue - low;
            }

            // Split the moved range if it wraps across the long boundary.
            if (newLow > newHigh) {
                addRange(changes, newLow, Long.MAX_VALUE, count);
                newLow = Long.MIN_VALUE;
            }
            addRange(changes, newLow, newHigh, count);
        }

        long[] points = new long[changes.size()];
        int i = 0;
        for (long point : changes.keySet())
            points[i++] = point;
        java.util.Arrays.sort(points);

        Map<String, Long> nextRanges = new HashMap<>();
        long start = Long.MIN_VALUE;
        long count = 0;

        for (long point : points) {
            long change = changes.get(point);
            if (change == 0) continue;

            // The old count applies through the value just before this point.
            if (count != 0)
                nextRanges.put(start + ":" + (point - 1), count);
            count += change;
            start = point;
        }

        if (count != 0)
            nextRanges.put(start + ":" + Long.MAX_VALUE, count);
        return nextRanges;
    }

    public void addRange(Map<Long, Long> changes, long low, long high, long count) {
        changes.put(low, changes.getOrDefault(low, 0L) + count);
        if (high != Long.MAX_VALUE) {
            long stop = high + 1;
            changes.put(stop, changes.getOrDefault(stop, 0L) - count);
        }
    }
}