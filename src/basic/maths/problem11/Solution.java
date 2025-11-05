package basic.maths.problem11;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter both the numbers for which you want to calculate GCD:");

        System.out.print("first number : ");
        int firstNumber = scanner.nextInt();
        System.out.println();
        System.out.print("second number : ");
        int secondNumber = scanner.nextInt();
        int gcd = findLCM(firstNumber, secondNumber);
        System.out.println(gcd + " is the lcm of "+ firstNumber + " and "+secondNumber);
    }

    private static int findLCM(int firstNumber, int secondNumber) {
        int lcm = firstNumber * secondNumber;
        for(int i = 1; i<lcm; i++){
            int tempLcm = secondNumber * i;
            if(tempLcm % firstNumber == 0){
                lcm = Math.min(lcm, tempLcm);
            }
        }
        return lcm;
    }
}
