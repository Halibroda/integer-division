package ua.com.foxminded.integerdivision;

import static ua.com.foxminded.integerdivision.IntegerUtility.*;

import java.util.ArrayList;
import java.util.List;

public class IntegerDivision {

    public DivisionResult dividet(int dividend, int divisor) {
        DivisionResult result = new DivisionResult(dividend, divisor);
        if (divisor == 0) {
            throw new ArithmeticException("Division by zero");
        }
        int[] digitsOfDividend = splitToDigits(dividend);
        int firstIncompleteDividendIndex = 1;
        int incompleteDividend = digitsOfDividend[0];
        while (incompleteDividend / divisor == 0) {
            if (firstIncompleteDividendIndex == countLengthOf(dividend)) {
                break;
            }
            incompleteDividend = concatenate(incompleteDividend, digitsOfDividend[firstIncompleteDividendIndex]);
            firstIncompleteDividendIndex++;
        }
        int quotient = incompleteDividend / divisor;
        int reminder = incompleteDividend % divisor;
        DivisionStep step = new DivisionStep(incompleteDividend, quotient * divisor);
        List<DivisionStep> steps = new ArrayList<>();
        steps.add(step);
        for (int i = firstIncompleteDividendIndex; i < countLengthOf(dividend); i++) {
            incompleteDividend = concatenate(reminder, digitsOfDividend[i]);
            quotient = concatenate(quotient, incompleteDividend / divisor);
            reminder = incompleteDividend % divisor;
            step = new DivisionStep(incompleteDividend, incompleteDividend - reminder);
            steps.add(step);
        }
        result.setQuotient(quotient);
        result.setRemainder(reminder);
        result.setSteps(steps);
        return result;
    }

    public DivisionResult divide(int dividend, int divisor) {
        DivisionResult result = new DivisionResult(dividend, divisor);
        if (divisor == 0) {
            throw new ArithmeticException("Division by zero");
        }
        int[] digitsOfDividend = splitToDigits(dividend);
        int incompleteDividend = digitsOfDividend[0];
        int quotient = 0;
        int reminder = 0;
        DivisionStep step;
        List<DivisionStep> steps = new ArrayList<>();
        for (int i = 1; i < countLengthOf(dividend); i++) {
            if (incompleteDividend / divisor == 0) {
                quotient = concatenate(quotient, incompleteDividend / divisor);
                if (quotient != 0) {
                    reminder = incompleteDividend % divisor;
                    step = new DivisionStep(incompleteDividend, incompleteDividend - reminder);
                    steps.add(step);
                }
                incompleteDividend = concatenate(incompleteDividend, digitsOfDividend[i]);
                continue;
            }
            quotient = concatenate(quotient, incompleteDividend / divisor);
            reminder = incompleteDividend % divisor;
            step = new DivisionStep(incompleteDividend, incompleteDividend - reminder);
            steps.add(step);
            incompleteDividend = concatenate(reminder, digitsOfDividend[i]);
        }
        quotient = concatenate(quotient, incompleteDividend / divisor);
        reminder = incompleteDividend % divisor;
        step = new DivisionStep(incompleteDividend, incompleteDividend - reminder);
        steps.add(step);
        result.setQuotient(quotient);
        result.setRemainder(reminder);
        result.setSteps(steps);
        return result;
    }
    
}
