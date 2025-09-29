package basic.maths.problem6;

import java.util.Scanner;

public class Solution {

    public static int factorial(int userInputNumber) {
        int factorial = 1;
        if(userInputNumber >= 0 && userInputNumber <= 10) {
            while(userInputNumber > 0){
                factorial = factorial * userInputNumber;
                --userInputNumber;
            }
        } else {
            throw new IllegalArgumentException("The number should be >= 0 and <= 5000");
        }
        return factorial;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the number you want to check for palindrome ");
        int userInputNumber = scanner.nextInt();
        System.out.println("The factorial of the number "+userInputNumber+" is "+factorial(userInputNumber));
    }
}
