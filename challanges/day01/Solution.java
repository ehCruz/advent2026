package challanges.day01;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Solution {

    public static void main(String[] args) throws Exception {
        Path path = Paths.get("challanges/day01/input.txt");

        Stream<String> lines = Files.lines(path);

        Map<Integer, Integer> map = new HashMap<>();

        lines.forEach(l -> {
            Integer key = Integer.valueOf(l);
            if (map.containsKey(key)) 
                map.put(key, map.get(key) + 1);
            else
                map.put(key, 0);
        });

        lines.close();

        List<Integer> sortedList = map.entrySet()
            .stream()
            .sorted(Map.Entry.<Integer, Integer>comparingByValue())
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());


        Integer max = sortedList.get(sortedList.size() - 1) * sortedList.get(sortedList.size() - 2) * sortedList.get(sortedList.size() - 3);
        System.out.println("Part One\nMax: " + max);
        
        Integer min = sortedList.get(0) * sortedList.get(1) * sortedList.get(2);
        System.out.println("Part Two\nMin: " + min);
    }

}
