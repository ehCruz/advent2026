package challanges.day02;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Solution {

    private static final Map<Character, Integer> baseCoordinates = new HashMap<>();
    static {
        baseCoordinates.put('r', 6);
        baseCoordinates.put('o', 1);
        baseCoordinates.put('y', 2);
        baseCoordinates.put('g', 3);
        baseCoordinates.put('b', 4);
        baseCoordinates.put('v', 5);
    }

    public static void main(String[] args) throws Exception {
        Path path = Paths.get("challanges/day02/input.txt");

        List<Character> coordinates = new ArrayList<>();

        for (char c : Files.readAllLines(path).get(0).toCharArray()) {
            coordinates.add(c);
        }

        System.out.println(getValue(coordinates));

        List<Character> orderedList = orderByHighestBasedOnCoordinates(coordinates);
        System.out.println(getValue(orderedList));
    }

    private static int getValue(List<Character> coordinates) {
        int sum = 0;
        char pointer = 'r';
        for (int i = 0; i < coordinates.size(); i++) {
            char c = coordinates.get(i);

            int position = baseCoordinates.get(pointer);
            int destination = baseCoordinates.get(c);

            int distance = (((destination - position) % baseCoordinates.size()) + baseCoordinates.size())
                    % baseCoordinates.size();

            sum += distance == 0 ? baseCoordinates.size() : distance;
            pointer = c;
        }
        return sum;
    }

    private static List<Character> orderByHighestBasedOnCoordinates(List<Character> coordinates) {
        coordinates.sort((c1, c2) -> baseCoordinates.get(c2) - baseCoordinates.get(c1));
        return coordinates;
    }
}
