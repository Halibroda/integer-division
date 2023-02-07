package ua.com.foxminded.integerdivision;

import static ua.com.foxminded.integerdivision.IntegerUtility.*;

public class DivisionFormatter {

    private static final String WHITESPACE = " ";
    private static final String UNDERSCORE = "_";
    private static final String HYPHEN = "-";
    private static final String VERTICAL_BAR = "|";
    private static final String NEW_LINE = System.lineSeparator();

    public String format(DivisionResult result) {
        StringBuilder formattedResult = new StringBuilder();
        if (result.getQuotient() == 0 || result.getSteps() == null) {
            formattedResult.append(formatErrorHeader(result));
            return formattedResult.toString();
        }
        formattedResult.append(formatHeader(result));
        for (int i = 1; i < countLengthOf(result.getQuotient()); i++) {
            formattedResult.append(formatStep(result, i));
        }
        formattedResult.append(formatReminder(result));
        return formattedResult.toString();
    }

    private String formatHeader(DivisionResult result) {
        int dividend = result.getDividend();
        int quotient = result.getQuotient();
        int subtrahend = result.getSteps().get(0).getMultiplication();
        int numberOfWhitespaces = countLengthOf(dividend) - countLengthOf(subtrahend);
        int numberOfHyphenForQuotient = countLengthOf(quotient);
        int numberOfHyphenForSubtrahend = countLengthOf(subtrahend);
        return (UNDERSCORE + dividend + VERTICAL_BAR + result.getDivisor() + NEW_LINE + WHITESPACE
                + subtrahend + repeat(numberOfWhitespaces, WHITESPACE) + VERTICAL_BAR
                + repeat(numberOfHyphenForQuotient, HYPHEN) + NEW_LINE + WHITESPACE
                + repeat(numberOfHyphenForSubtrahend, HYPHEN) + repeat(numberOfWhitespaces, WHITESPACE) + VERTICAL_BAR
                + quotient + NEW_LINE);
    }

    private String formatStep(DivisionResult result, int i) {
        int minuend = result.getSteps().get(i).getIncompleteDividend();
        int subtrahend = result.getSteps().get(i).getMultiplication();
        int subtrahendLenght = countLengthOf(result.getSteps().get(i).getMultiplication());
        int numberOfWhitespaces = countLengthOf(result.getSteps().get(0).getIncompleteDividend()) + i - 1;
        if (i > 0 && result.getSteps().get(i - 1).getMultiplication()
                - result.getSteps().get(i - 1).getIncompleteDividend() == 0) {
            numberOfWhitespaces++;
        }
        return (repeat(numberOfWhitespaces - 1, WHITESPACE) + UNDERSCORE + minuend + NEW_LINE
                + repeat(numberOfWhitespaces, WHITESPACE) + subtrahend + NEW_LINE
                + repeat(numberOfWhitespaces, WHITESPACE) + repeat(subtrahendLenght, HYPHEN) + NEW_LINE);
    }

    private String formatReminder(DivisionResult result) {
        int dividend = result.getDividend();
        int reminder = result.getRemainder();
        int numberOfWhitespaces = countLengthOf(dividend) - countLengthOf(reminder);
        return (repeat(numberOfWhitespaces + 1, WHITESPACE) + reminder);
    }

    private String formatErrorHeader(DivisionResult result) {
        int dividend = result.getDividend();
        int divisor = result.getDivisor();
        int numberOfWhitespaces = countLengthOf(dividend);
        String errorMassage = "error";
        int numberOfHyphen = errorMassage.length();
        return (dividend + VERTICAL_BAR + divisor + NEW_LINE + repeat(numberOfWhitespaces, WHITESPACE) + VERTICAL_BAR
                + repeat(numberOfHyphen, HYPHEN) + NEW_LINE + repeat(numberOfWhitespaces, WHITESPACE) + VERTICAL_BAR
                + errorMassage);
    }
    
    private static String repeat(int count, String with) {
        return new String(new char[count]).replace("\0", with);
    }

}
