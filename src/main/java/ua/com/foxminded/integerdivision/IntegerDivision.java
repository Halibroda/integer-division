package ua.com.foxminded.integerdivision;

import static ua.com.foxminded.integerdivision.IntegerUtility.*;

import java.util.ArrayList;
import java.util.List;

public class IntegerDivision {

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
