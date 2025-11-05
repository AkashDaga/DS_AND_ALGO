package basic.hashing.problem2;

import com.sun.source.tree.Tree;

import java.lang.reflect.Array;
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter the size of the array : ");
        int sizeOfTheArray = scanner.nextInt();
        int[] numbersArray = new int[sizeOfTheArray];
        for (int i = 0; i < sizeOfTheArray; i++) {
            System.out.print("please enter the number at index " + i + " : ");
            numbersArray[i] = scanner.nextInt();
            System.out.print("\n");
        }

        int mostFrequentElement = nThMostFrequentElement(numbersArray);
        System.out.println("The most frequent element in the array is : " + mostFrequentElement);
    }

    private static int nThMostFrequentElement(int[] numbersArray) {
        int n = 2;

        //create the priority queue logic
        TreeMap<Integer, Set<Integer>> frequencyElementsMap = new TreeMap<>(Comparator.reverseOrder());

        // create the frequencies map
        HashMap<Integer, Integer> elementsFrequencyMap = new HashMap<>();
        for (int element : numbersArray) {
            elementsFrequencyMap.put(element, elementsFrequencyMap.getOrDefault(element, 0) + 1);
        }

        // push entries inside priority queue by maintaining size
        for (Map.Entry<Integer, Integer> entry : elementsFrequencyMap.entrySet()) {
            Set<Integer> set = frequencyElementsMap.getOrDefault(entry.getValue(), new TreeSet<>());
            set.add(entry.getKey());
            frequencyElementsMap.put(entry.getValue(), set);
        }

        System.out.println(frequencyElementsMap);

        int count = 0;
        for (Map.Entry<Integer, Set<Integer>> entry : frequencyElementsMap.entrySet()) {
            count++;
            if (count == n) {
                // Return the smallest element in this frequency bucket
                return entry.getValue().iterator().next();
            }
        }

        return -1;
    }

}
