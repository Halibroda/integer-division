package ua.com.foxminded.integerdivision;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

class DivisionFormatterTest {

    private DivisionFormatter formatter = new DivisionFormatter();
    
    @Test
    void format_divisionResultNumberOne_correctLine() {
        DivisionResult divisionResult = new DivisionResult(78945, 4);
        divisionResult.setQuotient(19736);
        divisionResult.setRemainder(1);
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
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder("_78945|4");
        expected.append(System.lineSeparator() + " 4    |-----");
        expected.append(System.lineSeparator() + " -    |19736");
        expected.append(System.lineSeparator() + "_38");
        expected.append(System.lineSeparator() + " 36");
        expected.append(System.lineSeparator() + " --");
        expected.append(System.lineSeparator() + " _29");
        expected.append(System.lineSeparator() + "  28");
        expected.append(System.lineSeparator() + "  --");
        expected.append(System.lineSeparator() + "  _14");
        expected.append(System.lineSeparator() + "   12");
        expected.append(System.lineSeparator() + "   --");
        expected.append(System.lineSeparator() + "   _25");
        expected.append(System.lineSeparator() + "    24");
        expected.append(System.lineSeparator() + "    --");
        expected.append(System.lineSeparator() + "     1");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }

    @Test
    void format_divisionResultNumberTwo_correctLine() {
        DivisionResult divisionResult = new DivisionResult(1111, 11);
        divisionResult.setQuotient(101);
        divisionResult.setRemainder(0);
        ArrayList<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(11, 11);
        DivisionStep stepTwo = new DivisionStep(1, 0);
        DivisionStep stepThree = new DivisionStep(11, 11);
        steps.add(stepOne);
        steps.add(stepTwo);
        steps.add(stepThree);
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder("_1111|11");
        expected.append(System.lineSeparator() + " 11  |---");
        expected.append(System.lineSeparator() + " --  |101");
        expected.append(System.lineSeparator() + "  _1");
        expected.append(System.lineSeparator() + "   0");
        expected.append(System.lineSeparator() + "   -");
        expected.append(System.lineSeparator() + "  _11");
        expected.append(System.lineSeparator() + "   11");
        expected.append(System.lineSeparator() + "   --");
        expected.append(System.lineSeparator() + "    0");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }
}
