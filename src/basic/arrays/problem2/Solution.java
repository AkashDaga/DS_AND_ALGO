package basic.arrays.problem2;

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

        int oddElements = oddElements(numbersArray, sizeOfTheArray);
        System.out.println("The odd elements of the array : " + oddElements);
    }

    private static int oddElements(int[] numbersArray, int sizeOfTheArray) {
        int oddElementsCount = 0;
        for (int i = 0; i < sizeOfTheArray; i++) {
            if (numbersArray[i] % 2 != 0) {
                oddElementsCount ++;
            }
        }
        return oddElementsCount;
    }
}
