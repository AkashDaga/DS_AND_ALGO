package basic.maths.problem3;

import java.util.Scanner;

public class Solution {
    public static int reverseNumber(int userInputNumber) {
        int reversedNumber = 0;
        if(userInputNumber >= 0 && userInputNumber <= 5000) {
            while(userInputNumber > 0){
                int remainder = userInputNumber % 10;
                reversedNumber = (reversedNumber * 10) + remainder;
                userInputNumber = userInputNumber / 10;
            }
        } else {
            throw new IllegalArgumentException("The number should be >= 0 and <= 5000");
        }
        return reversedNumber;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the number you want to calculate");
        int userInputNumber = scanner.nextInt();
        System.out.println("the reverse number of " + userInputNumber + " is " + reverseNumber(userInputNumber) + " this ");
    }
}
