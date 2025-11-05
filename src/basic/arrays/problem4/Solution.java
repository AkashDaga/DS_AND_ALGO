package basic.arrays.problem4;

import java.util.Arrays;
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

        int[] reverse = reverse(numbersArray, sizeOfTheArray);
        System.out.println("reverse array  -> " + Arrays.toString(reverse));
    }

    private static int[] reverse(int[] numbersArray, int sizeOfTheArray) {
        int startPoint = 0;
        int endPoint = sizeOfTheArray-1;

        while(startPoint < endPoint){
            int temp = numbersArray[endPoint];
            numbersArray[endPoint] = numbersArray[startPoint];
            numbersArray[startPoint] = temp;

            startPoint++;
            endPoint--;
        }

        return numbersArray;
    }
}
