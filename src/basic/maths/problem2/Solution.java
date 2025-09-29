package basic.maths.problem2;

import java.util.Scanner;

public class Solution {
    public static int countOddDigit(int userInputNumber) {
        int oddDigitCount = 0;

        if(userInputNumber >= 0 && userInputNumber <= 5000) {
            while(userInputNumber > 0){
                int digitOfNumber = userInputNumber % 10;
                if(digitOfNumber % 2 != 0){
                    ++oddDigitCount;
                }
                userInputNumber = userInputNumber / 10;
            }
        } else {
            throw new IllegalArgumentException("The number should be >= 0 and <= 5000");
        }

        return oddDigitCount;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the number you want to calculate");
        int userInputNumber = scanner.nextInt();
        System.out.println("the number " + userInputNumber + " have " + countOddDigit(userInputNumber) + " odd digits ");
    }
}
