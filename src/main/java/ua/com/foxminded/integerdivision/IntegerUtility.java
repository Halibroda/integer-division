package ua.com.foxminded.integerdivision;

public class IntegerUtility {

    private IntegerUtility() {
        throw new IllegalStateException("Utility class");
    }

    public static int countLengthOf(int number) {
        int lenght = 1;
        while (number / 10 > 0) {
            number /= 10;
            lenght++;
        }
        return lenght;
    }

    public static int[] splitToDigits(int number) {
        int lengthOfNumber = countLengthOf(number);
        int[] result = new int[lengthOfNumber];
        for (int i = 0; i < lengthOfNumber; i++) {
            result[lengthOfNumber - i - 1] = number % 10;
            number /= 10;
        }
        return result;
    }

    public static int concatenate(int number, int digitNumber) {
        return (int) ((number * Math.pow(10, countLengthOf(digitNumber)) + digitNumber));
    }

}