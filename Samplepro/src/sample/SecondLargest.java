package sample;

import java.util.*;

public class SecondLargest {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 25, 8, 25, 20);
        Set<Integer> unique = new TreeSet<>(list);
        List<Integer> sortedList = new ArrayList<>(unique);
        
        if (sortedList.size() < 2) {
            System.out.println("No second largest number.");
        } else {
            System.out.println("Second largest number: " + sortedList.get(sortedList.size() - 2));
        }
    }
}
