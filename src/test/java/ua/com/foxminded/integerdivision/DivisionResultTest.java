package ua.com.foxminded.integerdivision;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DivisionResultTest {

    private DivisionResult resultNumberOne;
    private DivisionResult resultNumberTwo;
    
    @BeforeEach
    void setUpResultNumberOne() throws Exception {
        resultNumberOne = new DivisionResult(78945, 4);
        resultNumberOne.setQuotient(19736);
        resultNumberOne.setRemainder(1);
        ArrayList<DivisionStep> steps = new ArrayList<>();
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
        resultNumberOne.setSteps(steps);
    }

    @Test
    void divide_seventyEightThousandNineHundredFortyFiveAndFour_resultNumberOne() {
        IntegerDivision integerDivision = new IntegerDivision();
        assertEquals(resultNumberOne, integerDivision.divide(78945, 4));
    }

    @BeforeEach
    void setUpResultNumberTwo() throws Exception {
        resultNumberTwo = new DivisionResult(1111, 11);
        resultNumberTwo.setQuotient(101);
        resultNumberTwo.setRemainder(0);
        ArrayList<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(11, 11);
        DivisionStep stepTwo = new DivisionStep(1, 0);
        DivisionStep stepThree = new DivisionStep(11, 11);
        steps.add(stepOne);
        steps.add(stepTwo);
        steps.add(stepThree);
        resultNumberTwo.setSteps(steps);
    }

    @Test
    void divide_oneThousandOneHundredElevenAnd11_resultNumberTwo() {
        IntegerDivision integerDivision = new IntegerDivision();
        assertEquals(resultNumberTwo, integerDivision.divide(1111, 11));
    }
    
}

