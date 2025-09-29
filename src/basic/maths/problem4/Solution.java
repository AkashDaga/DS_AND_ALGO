package basic.maths.problem4;

import java.util.Scanner;

public class Solution {

    public static boolean isPalindrome(int userInputNumber) {
        return userInputNumber == reverseNumber(userInputNumber);
    }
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
        System.out.println("Please enter the number you want to check for palindrome ");
        int userInputNumber = scanner.nextInt();
        String message = isPalindrome(userInputNumber) ? " a " : " not a ";
        System.out.println(userInputNumber + " is"  + message + " palindrome number. ");
    }
}
