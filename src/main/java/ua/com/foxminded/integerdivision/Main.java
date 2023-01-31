package ua.com.foxminded.integerdivision;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int[] intResult = readLine();
        int dividend = intResult[0];
        int divider = intResult[1];
        IntegerDivision integerDivision = new IntegerDivision();
        DivisionResult result = integerDivision.divide(dividend, divider);
        DivisionFormatter formatter = new DivisionFormatter();
        System.out.println(formatter.format(result));
    }

    static int[] readLine() {
        int[] numbers = new int[2];
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter dividend: ");
        numbers[0] = scanner.nextInt();
        System.out.print("Enter divisor: ");
        numbers[1] = scanner.nextInt();
        scanner.close();
        return numbers;
    }

}