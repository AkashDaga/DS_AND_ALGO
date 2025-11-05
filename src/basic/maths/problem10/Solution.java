package basic.maths.problem10;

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
        int gcd = findGCD(firstNumber, secondNumber);
        System.out.println(gcd + " is the gcd of "+ firstNumber + " and "+secondNumber);
    }

    private static int findGCD(int firstNumber, int secondNumber) {
        int gcd = 1;
        int limit = Math.min(firstNumber, secondNumber);

        while(limit > 1){
            if (firstNumber % limit == 0 && secondNumber % limit == 0){
                gcd = Math.max(gcd, limit);
            }

            limit --;
        }

        return gcd;
    }
}
