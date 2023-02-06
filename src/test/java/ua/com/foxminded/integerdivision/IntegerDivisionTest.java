package ua.com.foxminded.integerdivision;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class IntegerDivisionTest {

    @Test
    void format_divisionResultNumberOne_correctResult() {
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
        IntegerDivision integerDivision = new IntegerDivision();
        assertEquals(true, integerDivision.divide(78945, 4).equalTo(expectedDivisionResult));
    }

    @Test
    void format_divisionResultNumberTwo_correctResult() {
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
        IntegerDivision integerDivision = new IntegerDivision();
        assertEquals(true, integerDivision.divide(1111, 11).equalTo(expectedDivisionResult));
    }

}
