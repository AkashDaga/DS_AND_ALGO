package basic.arrays.problem1;

import java.util.Arrays;
import java.util.LinkedList;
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

        int sum = sum(numbersArray, sizeOfTheArray);
        System.out.println("The sum of all the numbers is : " + sum);
    }

    private static int sum(int[] numbersArray, int sizeOfTheArray) {
        int sum = 0;
        for (int i = 0; i < sizeOfTheArray; i++) {
            sum = sum + numbersArray[i];
        }

        return sum;
    }


}
