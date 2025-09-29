package basic.maths.problem7;

import java.util.Scanner;

public class Solution {

    public static boolean isPerfect(int userInputNumber) {
        if(userInputNumber < 1 || userInputNumber >5000)
            return false;

        int startingDivisor = 1;
        int calculatedNumber = 0;
        while(startingDivisor < userInputNumber){
            if(userInputNumber % startingDivisor == 0){
                calculatedNumber = calculatedNumber + startingDivisor;
            }
            ++startingDivisor;
        }

        return calculatedNumber == userInputNumber;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the number you want to check for palindrome ");
        int userInputNumber = scanner.nextInt();
        String message = isPerfect(userInputNumber) ? " a " : " not a ";
        System.out.println("The number "+userInputNumber+" is "+message+"perfect number");
    }
}
