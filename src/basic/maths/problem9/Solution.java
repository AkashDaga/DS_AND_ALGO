package basic.maths.problem9;

import java.util.Scanner;

public class Solution {


    public static int primeUptoN(int userInputNumber) {
        int count = 0;
        while(userInputNumber > 1){
            if(isPrimeNumber(userInputNumber)){
                count++;
            }
            userInputNumber--;
        }
        return count;
    }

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
        int count = primeUptoN(userInputNumber);
        System.out.println(count + " prime numbers are present in the range 1 to "+ userInputNumber);
    }
}