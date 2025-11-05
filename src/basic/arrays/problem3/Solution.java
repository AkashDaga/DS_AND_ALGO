package basic.arrays.problem3;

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

        boolean isSorted = isSorted(numbersArray, sizeOfTheArray);
        System.out.println("is the array sorted?  -> " + isSorted);
    }

    private static boolean isSorted(int[] numbersArray, int sizeOfTheArray) {

        boolean isSorted = sizeOfTheArray == 1;

        int slidingWindowFactor = 1;

        for(int i = 0; i < sizeOfTheArray-1; i++){
            if(numbersArray[i] <= numbersArray[i+slidingWindowFactor]){
                isSorted = true;
            } else {
                isSorted = false;
                break;
            }
        }

        return isSorted;
    }
}
