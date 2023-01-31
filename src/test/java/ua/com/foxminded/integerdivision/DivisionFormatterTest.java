package ua.com.foxminded.integerdivision;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DivisionFormatterTest {

    private DivisionFormatter formatter = new DivisionFormatter();
    private DivisionResult divisionResultNumberOne;
    private DivisionResult divisionResultNumberTwo;

    @BeforeEach
    void setUpDivisionResultNumberOne() throws Exception {
        divisionResultNumberOne = new DivisionResult(78945, 4);
        divisionResultNumberOne.setQuotient(19736);
        divisionResultNumberOne.setRemainder(1);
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
        divisionResultNumberOne.setSteps(steps);
    }

    @Test
    void format_divisionResultNumberOne_correctLine() {
        assertEquals("_78945|4\n" + " 4    |-----\n" + " -    |19736\n" + "_38\n" + " 36\n" + " --\n" + " _29\n"
                + "  28\n" + "  --\n" + "  _14\n" + "   12\n" + "   --\n" + "   _25\n" + "    24\n" + "    --\n"
                + "     1", formatter.format(divisionResultNumberOne));
    }

    @BeforeEach
    void setUpResultNumberTwo() throws Exception {
        divisionResultNumberTwo = new DivisionResult(1111, 11);
        divisionResultNumberTwo.setQuotient(101);
        divisionResultNumberTwo.setRemainder(0);
        ArrayList<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(11, 11);
        DivisionStep stepTwo = new DivisionStep(1, 0);
        DivisionStep stepThree = new DivisionStep(11, 11);
        steps.add(stepOne);
        steps.add(stepTwo);
        steps.add(stepThree);
        divisionResultNumberTwo.setSteps(steps);
    }

    @Test
    void format_divisionResultNumberTwo_correctLine() {
        assertEquals("_1111|11\n" + " 11  |---\n" + " --  |101\n" + "  _1\n" + "   0\n" + "   -\n" + "  _11\n"
                + "   11\n" + "   --\n" + "    0", formatter.format(divisionResultNumberTwo));
    }
}
