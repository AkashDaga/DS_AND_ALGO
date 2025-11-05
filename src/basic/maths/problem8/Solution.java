package basic.maths.problem8;

import java.util.Scanner;

public class Solution {

    public static boolean isPrimeNumber(int userInputNumber) {
        if(userInputNumber < 1 || userInputNumber >5000)
            return false;

        int divisor = 2;
        boolean isPrimeNumebr = true;
        while(divisor < userInputNumber){
            if(userInputNumber % divisor == 0){
                isPrimeNumebr = false;
                break;
            }
            ++divisor;
        }

        return isPrimeNumebr;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the number you want to check for palindrome ");
        int userInputNumber = scanner.nextInt();
        String message = isPrimeNumber(userInputNumber) ? " a " : " not a ";
        System.out.println("The number "+userInputNumber+" is "+message+"prime number");
    }
}