package sample;

import java.util.*;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        String input = "swiss";
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : input.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("First non-repeating character: " + entry.getKey());
                return;
            }
        }

        System.out.println("No non-repeating character found.");
    }
}
