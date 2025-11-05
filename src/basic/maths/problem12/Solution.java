package basic.maths.problem12;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter the number tp find out it's divisors: ");
        int number = scanner.nextInt();
        int[] divisors = findDivisors(number);
        System.out.println(Arrays.toString(divisors) + " are the divisors of number " + number);
    }

    private static int[] findDivisors(int number) {
        LinkedList<Integer> divisors = new LinkedList<>();
        divisors.addLast(1);

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                divisors.addLast(i);
            }
        }

        if(number > 1){
            divisors.addLast(number);
        }

        int[] divisorArray = new int[divisors.size()];
        for (int i = 0; i < divisors.size(); i++) {
            divisorArray[i] = divisors.get(i);
        }

        return divisorArray;
    }
}
