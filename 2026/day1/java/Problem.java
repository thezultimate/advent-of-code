import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Problem {
    
    public int problemPart1(String[] input) {
        Map<String, Integer> map = new HashMap<>();
        for (String s : input) {
            if (!map.containsKey(s)) {
                map.put(s, 1);
            } else {
                map.put(s, map.get(s) + 1);
            }
        }

        Map<String, Integer> sortedMap = map.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (oldValue, newValue) -> oldValue,
                LinkedHashMap::new
            ));

        List<String> firstThreeKeys = sortedMap.keySet()
            .stream()
            .limit(3)
            .toList();

        int result = Integer.parseInt(firstThreeKeys.get(0)) * Integer.parseInt(firstThreeKeys.get(1)) * Integer.parseInt(firstThreeKeys.get(2));

        return result;
    }

    public int problemPart2(String[] input) {
        Map<String, Integer> map = new HashMap<>();
        for (String s : input) {
            if (!map.containsKey(s)) {
                map.put(s, 1);
            } else {
                map.put(s, map.get(s) + 1);
            }
        }

        Map<String, Integer> sortedMap = map.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue())
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (oldValue, newValue) -> oldValue,
                LinkedHashMap::new
            ));

        List<String> firstThreeKeys = sortedMap.keySet()
            .stream()
            .limit(3)
            .toList();

        int result = Integer.parseInt(firstThreeKeys.get(0)) * Integer.parseInt(firstThreeKeys.get(1)) * Integer.parseInt(firstThreeKeys.get(2));

        return result;
    }
}