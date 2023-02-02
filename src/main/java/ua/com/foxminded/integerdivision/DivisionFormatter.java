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
        formattedResult.append(calculateFirstLine(result));
        formattedResult.append(calculateSecondLine(result));
        formattedResult.append(calculateThirdLine(result));
        for (int i = 1; i < countLengthOf(result.getQuotient()); i++) {
            formattedResult.append(calculateFirstSubtractionLine(result, i));
            formattedResult.append(calculateSecondSubtractLine(result, i));
            formattedResult.append(calculateThirdSubtractLine(result, i));
        }
        formattedResult.append(calculateLastLine(result));
        return formattedResult.toString();
    }

    private String calculateFirstLine(DivisionResult result) {
        return (UNDERSCORE + result.getDividend() + VERTICAL_BAR + result.getDivisor() + NEW_LINE);
    }

    private String calculateSecondLine(DivisionResult result) {
        int dividend = result.getDividend();
        int quotient = result.getQuotient();
        int subtrahend = result.getSteps().get(0).getMultiplication();
        int numberOfWhitespaces = countLengthOf(dividend) - countLengthOf(subtrahend);
        int numberOfHyphen = countLengthOf(quotient);
        return (WHITESPACE + subtrahend + repeat(numberOfWhitespaces, WHITESPACE) + VERTICAL_BAR
                + repeat(numberOfHyphen, HYPHEN) + NEW_LINE);
    }

    private String calculateThirdLine(DivisionResult result) {
        int dividend = result.getDividend();
        int quotient = result.getQuotient();
        int subtrahend = result.getSteps().get(0).getMultiplication();
        int numberOfWhitespaces = countLengthOf(dividend) - countLengthOf(subtrahend);
        int numberOfHyphen = countLengthOf(subtrahend);
        return (WHITESPACE + repeat(numberOfHyphen, HYPHEN) + repeat(numberOfWhitespaces, WHITESPACE) + VERTICAL_BAR
                + quotient + NEW_LINE);
    }

    private String calculateFirstSubtractionLine(DivisionResult result, int i) {
        int minuend = result.getSteps().get(i).getIncompleteDividend();
        int numberOfWhitespaces = countLengthOf(result.getSteps().get(0).getIncompleteDividend()) + i - 1;
        if (i > 0 && result.getSteps().get(i - 1).getMultiplication()
                - result.getSteps().get(i - 1).getIncompleteDividend() == 0) {
            numberOfWhitespaces++;
        }
        return (repeat(numberOfWhitespaces - 1, WHITESPACE) + UNDERSCORE + minuend + NEW_LINE);
    }

    private String calculateSecondSubtractLine(DivisionResult result, int i) {
        int subtrahend = result.getSteps().get(i).getMultiplication();
        int numberOfWhitespaces = countLengthOf(result.getSteps().get(0).getIncompleteDividend()) + i - 1;
        if (i > 0 && result.getSteps().get(i - 1).getMultiplication()
                - result.getSteps().get(i - 1).getIncompleteDividend() == 0) {
            numberOfWhitespaces++;
        }
        return (repeat(numberOfWhitespaces, WHITESPACE) + subtrahend + NEW_LINE);
    }

    private String calculateThirdSubtractLine(DivisionResult result, int i) {
        int subtrahendLenght = countLengthOf(result.getSteps().get(i).getMultiplication());
        int numberOfWhitespaces = countLengthOf(result.getSteps().get(0).getIncompleteDividend()) + i - 1;
        if (i > 0 && result.getSteps().get(i - 1).getMultiplication()
                - result.getSteps().get(i - 1).getIncompleteDividend() == 0) {
            numberOfWhitespaces++;
        }
        return repeat(numberOfWhitespaces, WHITESPACE) + repeat(subtrahendLenght, HYPHEN) + NEW_LINE;
    }

    private String calculateLastLine(DivisionResult result) {
        int dividend = result.getDividend();
        int reminder = result.getRemainder();
        int numberOfWhitespaces = countLengthOf(dividend) - countLengthOf(reminder);
        return (repeat(numberOfWhitespaces + 1, WHITESPACE) + reminder);
    }

    private static String repeat(int count, String with) {
        return new String(new char[count]).replace("\0", with);
    }

}
