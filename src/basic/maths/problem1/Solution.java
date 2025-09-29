package basic.maths.problem1;

import java.util.Scanner;

public class Solution {
    public static int countDigit(int n) {
        int numberOfDigits = 1;
        while(n > 9){
            ++numberOfDigits;
            n = n / 10;
        }

        return  numberOfDigits;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the number you want to calculate");
        int userInputNumber = scanner.nextInt();
        if(userInputNumber >= 0 && userInputNumber <= 5000) {
            System.out.println("the number " + userInputNumber + " have " + countDigit(userInputNumber) + " digits ");
        } else {
            throw new IllegalArgumentException("The number should be >= 0 and <= 5000");
        }
    }
}
