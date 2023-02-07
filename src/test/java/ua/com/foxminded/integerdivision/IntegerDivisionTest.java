package ua.com.foxminded.integerdivision;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class IntegerDivisionTest {

    private IntegerDivision integerDivision = new IntegerDivision();

    @Test
    void divide_divisionResultNumberOne_correctResult() {
        DivisionResult expectedDivisionResult = new DivisionResult(78945, 4);
        expectedDivisionResult.setQuotient(19736);
        expectedDivisionResult.setRemainder(1);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(7, 4);
        DivisionStep stepTwo = new DivisionStep(38, 36);
        DivisionStep stepThree = new DivisionStep(29, 28);
        DivisionStep stepFour = new DivisionStep(14, 12);
        DivisionStep stepFive = new DivisionStep(25, 24);
        steps.add(stepOne);
        steps.add(stepTwo);
        steps.add(stepThree);
        steps.add(stepFour);
        steps.add(stepFive);
        expectedDivisionResult.setSteps(steps);
        assertEquals(expectedDivisionResult, integerDivision.divide(78945, 4));
    }

    @Test
    void divide_divisionResultNumberTwo_correctResult() {
        DivisionResult expectedDivisionResult = new DivisionResult(1111, 11);
        expectedDivisionResult.setQuotient(101);
        expectedDivisionResult.setRemainder(0);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(11, 11);
        DivisionStep stepTwo = new DivisionStep(1, 0);
        DivisionStep stepThree = new DivisionStep(11, 11);
        steps.add(stepOne);
        steps.add(stepTwo);
        steps.add(stepThree);
        expectedDivisionResult.setSteps(steps);
        assertEquals(expectedDivisionResult, integerDivision.divide(1111, 11));
    }

    @Test
    void format_dividendGraterThenDivisor_correctLine() {
        DivisionResult expectedDivisionResult = new DivisionResult(123, 234);
        expectedDivisionResult.setQuotient(0);
        expectedDivisionResult.setRemainder(123);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(123, 0);
        steps.add(stepOne);
        expectedDivisionResult.setSteps(steps);
        assertEquals(expectedDivisionResult, integerDivision.divide(123, 234));
    }

    @Test
    void format_dividendEqualsDivisor_correctLine() {
        DivisionResult expectedDivisionResult = new DivisionResult(7531, 7531);
        expectedDivisionResult.setQuotient(1);
        expectedDivisionResult.setRemainder(0);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(7531, 7531);
        steps.add(stepOne);
        expectedDivisionResult.setSteps(steps);
        assertEquals(expectedDivisionResult, integerDivision.divide(7531, 7531));
    }

    @Test
    void format_divisioonByZero_correctLine() {
        DivisionResult expectedDivisionResult = new DivisionResult(24680, 0);
        expectedDivisionResult.setQuotient(0);
        DivisionStep step = new DivisionStep(0, 0);
        List<DivisionStep> steps = new ArrayList<>();
        steps.add(step);
        expectedDivisionResult.setSteps(steps);
        expectedDivisionResult.setRemainder(0);
        assertEquals(expectedDivisionResult, integerDivision.divide(24680, 0));
    }
}
