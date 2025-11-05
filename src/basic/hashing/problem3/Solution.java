package basic.hashing.problem3;

import java.util.*;

public class Solution {
    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Please enter the size of the array : ");
//        int sizeOfTheArray = scanner.nextInt();
//        int[] numbersArray = new int[sizeOfTheArray];
//        for (int i = 0; i < sizeOfTheArray; i++) {
//            System.out.print("please enter the number at index " + i + " : ");
//            numbersArray[i] = scanner.nextInt();
//            System.out.print("\n");
//        }

        int[] array = {5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000, 5000};
        int mostFrequentElement = sumOfHighestAndLowestFrequentElement(array);
        System.out.println("The most frequent element in the array is : " + mostFrequentElement);
    }

    private static int sumOfHighestAndLowestFrequentElement(int[] numbersArray) {
        TreeMap<Integer, Set<Integer>> frequencyElementsMap = new TreeMap<>(Comparator.reverseOrder());

        HashMap<Integer, Integer> elementsFrequencyMap = new HashMap<>();
        for (int element : numbersArray) {
            elementsFrequencyMap.put(element, elementsFrequencyMap.getOrDefault(element, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : elementsFrequencyMap.entrySet()) {
            Set<Integer> set = frequencyElementsMap.getOrDefault(entry.getValue(), new TreeSet<>());
            set.add(entry.getKey());
            frequencyElementsMap.put(entry.getValue(), set);
        }

        System.out.println(frequencyElementsMap);
        int highestFrequency = frequencyElementsMap.pollFirstEntry().getKey();
        int lowestFrequency = highestFrequency;
        Map.Entry<Integer, Set<Integer>> lastEntry = frequencyElementsMap.pollLastEntry();
        if (Objects.nonNull(lastEntry)) {
            lowestFrequency = lastEntry.getKey();
        }

        return highestFrequency + lowestFrequency;
    }

}
