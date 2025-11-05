package basic.string.problem8;

import java.util.*;

public class Solution {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please Enter The String: ");
        String input = scanner.next();
        System.out.println();

        List<Character> characterList = frequencySort(input);
        System.out.println(characterList.toString());
    }

    private static List<Character> frequencySort(String input) {
        TreeMap<Character, Integer> frequencyMap = new TreeMap<>();
        for (int i = 0; i < input.length(); i++) {
            frequencyMap.put(input.charAt(i), frequencyMap.getOrDefault(input.charAt(i), 0) + 1);
        }

        return frequencyMap.entrySet()
                .stream()
                .sorted(
                        (entryItem1, entryItem2) ->
                                entryItem2.getValue() - entryItem1.getValue())
                .map(Map.Entry::getKey).toList();
    }


}
