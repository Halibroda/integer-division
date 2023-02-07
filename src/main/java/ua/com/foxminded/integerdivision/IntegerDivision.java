package ua.com.foxminded.integerdivision;

import static ua.com.foxminded.integerdivision.IntegerUtility.*;

import java.util.ArrayList;
import java.util.List;

public class IntegerDivision {

    public DivisionResult divide(int dividend, int divisor) {
        DivisionResult result = new DivisionResult(dividend, divisor);
        if (divisor == 0) {
            result.setQuotient(0);
            DivisionStep step = new DivisionStep(0, 0);
            List<DivisionStep> steps = new ArrayList<>();
            steps.add(step);
            result.setSteps(steps);
            result.setRemainder(0);
            return result;
        }
        if (dividend == divisor) {
            result.setQuotient(1);
            DivisionStep step = new DivisionStep(dividend, divisor);
            List<DivisionStep> steps = new ArrayList<>();
            steps.add(step);
            result.setSteps(steps);
            result.setRemainder(0);
            return result;
        }
        if (dividend < divisor) {
            result.setQuotient(0);
            DivisionStep step = new DivisionStep(dividend, 0);
            List<DivisionStep> steps = new ArrayList<>();
            steps.add(step);
            result.setSteps(steps);
            result.setRemainder(dividend);
            return result;
        }
        int[] digitsOfDividend = splitToDigits(dividend);
        int firstIncompleteDividendIndex = 1;
        int incompleteDividend = digitsOfDividend[0];
        while (incompleteDividend / divisor == 0) {
            firstIncompleteDividendIndex++;
            incompleteDividend = concatenate(incompleteDividend, digitsOfDividend[firstIncompleteDividendIndex]);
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

}
