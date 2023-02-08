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
        if (result.getDivisor() == 0) {
            formattedResult.append(formatDivisionByZero(result));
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
        int divisor = result.getDivisor();
        int quotient = result.getQuotient();
        int minuend = result.getSteps().get(0).getIncompleteDividend();
        int subtrahend = result.getSteps().get(0).getMultiplication();
        int numberOfWhitespacesBeforeSubtrahend = countLengthOf(minuend) - countLengthOf(subtrahend) + 1;
        int numberOfWhitespacesAfterSubtrahend = countLengthOf(dividend) - countLengthOf(minuend);
        int numberOfHyphenForQuotient = countLengthOf(quotient) <= countLengthOf(divisor) ? countLengthOf(divisor)
                : countLengthOf(quotient);
        int numberOfHyphenForSubtrahend = countLengthOf(minuend) - countLengthOf(subtrahend)
                + countLengthOf(subtrahend);
        return (UNDERSCORE + dividend + VERTICAL_BAR + divisor + NEW_LINE
                + repeat(numberOfWhitespacesBeforeSubtrahend, WHITESPACE) + subtrahend
                + repeat(numberOfWhitespacesAfterSubtrahend, WHITESPACE) + VERTICAL_BAR
                + repeat(numberOfHyphenForQuotient, HYPHEN) + NEW_LINE + WHITESPACE
                + repeat(numberOfHyphenForSubtrahend, HYPHEN) + repeat(numberOfWhitespacesAfterSubtrahend, WHITESPACE)
                + VERTICAL_BAR + quotient + NEW_LINE);
    }

    private String formatStep(DivisionResult result, int i) {
        int minuend = result.getSteps().get(i).getIncompleteDividend();
        int subtrahend = result.getSteps().get(i).getMultiplication();
        if (subtrahend == 0) {
            return "";
        }
        int subtrahendLenght = countLengthOf(result.getSteps().get(i).getMultiplication());
        int numberOfWhitespaces = 1 + countLengthOf(result.getDividend()) - (result.getSteps().size() - 1 - i)
                - countLengthOf(minuend);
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

    private String formatDivisionByZero(DivisionResult result) {
        int dividend = result.getDividend();
        int divisor = result.getDivisor();
        int numberOfWhitespaces = countLengthOf(dividend);
        String errorMassage = "Division by 0";
        return (dividend + VERTICAL_BAR + divisor + NEW_LINE + repeat(numberOfWhitespaces, WHITESPACE) + VERTICAL_BAR
                + "ERROR" + NEW_LINE + repeat(numberOfWhitespaces, WHITESPACE) + VERTICAL_BAR + errorMassage);
    }

    private static String repeat(int count, String with) {
        return new String(new char[count]).replace("\0", with);
    }

}
