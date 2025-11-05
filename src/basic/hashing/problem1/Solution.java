package basic.hashing.problem1;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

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

        int mostFrequentElement = mostFrequentElement(numbersArray);
        System.out.println("The most frequent element in the array is : " + mostFrequentElement);
    }

    /**
     * 1, 2, 2, 3, 3, 3
     * 44556
     * 55446
     * @param numbersArray
     * @return
     */
    private static int mostFrequentElement(int[] numbersArray) {
        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
        int smallestMostFrequentElement = Integer.MAX_VALUE;
        int smallestMostFrequentElementOccurence = Integer.MIN_VALUE;
        for (int element : numbersArray) {
            frequencyMap.put(element, frequencyMap.getOrDefault(element, 0) + 1);

            if(frequencyMap.get(element) == smallestMostFrequentElementOccurence && element <= smallestMostFrequentElement){
                smallestMostFrequentElementOccurence = frequencyMap.get(element);
                smallestMostFrequentElement = element;
            }else if(frequencyMap.get(element) > smallestMostFrequentElementOccurence){
                    smallestMostFrequentElementOccurence = frequencyMap.get(element);
                    smallestMostFrequentElement = element;
            }
        }

        return smallestMostFrequentElement;
    }


}
