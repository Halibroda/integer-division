package ua.com.foxminded.integerdivision;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class DivisionFormatterTest {

    private DivisionFormatter formatter = new DivisionFormatter();

    @Test
    void format_divisionResultNumberOne_correctLine() {
        DivisionResult divisionResult = new DivisionResult(78945, 4);
        divisionResult.setQuotient(19736);
        divisionResult.setRemainder(1);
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
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder();
        expected.append("_78945|4" + System.lineSeparator());
        expected.append(" 4    |-----" + System.lineSeparator());
        expected.append(" -    |19736" + System.lineSeparator());
        expected.append("_38" + System.lineSeparator());
        expected.append(" 36" + System.lineSeparator());
        expected.append(" --" + System.lineSeparator());
        expected.append(" _29" + System.lineSeparator());
        expected.append("  28" + System.lineSeparator());
        expected.append("  --" + System.lineSeparator());
        expected.append("  _14" + System.lineSeparator());
        expected.append("   12" + System.lineSeparator());
        expected.append("   --" + System.lineSeparator());
        expected.append("   _25" + System.lineSeparator());
        expected.append("    24" + System.lineSeparator());
        expected.append("    --" + System.lineSeparator());
        expected.append("     1");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }

    @Test
    void format_divisionResultNumberTwo_correctLine() {
        DivisionResult divisionResult = new DivisionResult(1111, 11);
        divisionResult.setQuotient(101);
        divisionResult.setRemainder(0);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(11, 11);
        DivisionStep stepTwo = new DivisionStep(1, 0);
        DivisionStep stepThree = new DivisionStep(11, 11);
        steps.add(stepOne);
        steps.add(stepTwo);
        steps.add(stepThree);
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder();
        expected.append("_1111|11" + System.lineSeparator());
        expected.append(" 11  |---" + System.lineSeparator());
        expected.append(" --  |101" + System.lineSeparator());
        expected.append("  _11" + System.lineSeparator());
        expected.append("   11" + System.lineSeparator());
        expected.append("   --" + System.lineSeparator());
        expected.append("    0");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }

    @Test
    void format_divisionResultNumberThree_correctLine() {
        DivisionResult divisionResult = new DivisionResult(7897, 456);
        divisionResult.setQuotient(17);
        divisionResult.setRemainder(225);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(789, 456);
        DivisionStep stepTwo = new DivisionStep(3337, 3192);
        steps.add(stepOne);
        steps.add(stepTwo);
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder();
        expected.append("_7897|456" + System.lineSeparator());
        expected.append(" 456 |---" + System.lineSeparator());
        expected.append(" --- |17" + System.lineSeparator());
        expected.append("_3337" + System.lineSeparator());
        expected.append(" 3192" + System.lineSeparator());
        expected.append(" ----" + System.lineSeparator());
        expected.append("  225");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }

    @Test
    void format_divisionResultNumberFour_correctLine() {
        DivisionResult divisionResult = new DivisionResult(134, 98);
        divisionResult.setQuotient(1);
        divisionResult.setRemainder(36);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(134, 98);
        steps.add(stepOne);
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder();
        expected.append("_134|98" + System.lineSeparator());
        expected.append("  98|--" + System.lineSeparator());
        expected.append(" ---|1" + System.lineSeparator());
        expected.append("  36");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }

    @Test
    void format_divisionResultNumberFive_correctLine() {
        DivisionResult divisionResult = new DivisionResult(86841, 694);
        divisionResult.setQuotient(125);
        divisionResult.setRemainder(91);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(868, 694);
        DivisionStep stepTwo = new DivisionStep(1744, 1388);
        DivisionStep stepThree = new DivisionStep(3561, 3470);
        steps.add(stepOne);
        steps.add(stepTwo);
        steps.add(stepThree);
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder();
        expected.append("_86841|694" + System.lineSeparator());
        expected.append(" 694  |---" + System.lineSeparator());
        expected.append(" ---  |125" + System.lineSeparator());
        expected.append("_1744" + System.lineSeparator());
        expected.append(" 1388" + System.lineSeparator());
        expected.append(" ----" + System.lineSeparator());
        expected.append(" _3561" + System.lineSeparator());
        expected.append("  3470" + System.lineSeparator());
        expected.append("  ----" + System.lineSeparator());
        expected.append("    91");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }

    @Test
    void format_divisionResultNumberSix_correctLine() {
        DivisionResult divisionResult = new DivisionResult(12, 1);
        divisionResult.setQuotient(12);
        divisionResult.setRemainder(0);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(1, 1);
        DivisionStep stepTwo = new DivisionStep(2, 2);
        steps.add(stepOne);
        steps.add(stepTwo);
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder();
        expected.append("_12|1" + System.lineSeparator());
        expected.append(" 1 |--" + System.lineSeparator());
        expected.append(" - |12" + System.lineSeparator());
        expected.append(" _2" + System.lineSeparator());
        expected.append("  2" + System.lineSeparator());
        expected.append("  -" + System.lineSeparator());
        expected.append("  0");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }
    
    @Test
    void format_dividendGraterThenDivisor_correctLine() {
        DivisionResult divisionResult = new DivisionResult(123, 234);
        divisionResult.setQuotient(0);
        divisionResult.setRemainder(123);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(123, 0);
        steps.add(stepOne);
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder();
        expected.append("_123|234" + System.lineSeparator());
        expected.append("   0|---" + System.lineSeparator());
        expected.append(" ---|0" + System.lineSeparator());
        expected.append(" 123");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }

    @Test
    void format_dividendEqualsDivisor_correctLine() {
        DivisionResult divisionResult = new DivisionResult(7531, 7531);
        divisionResult.setQuotient(1);
        divisionResult.setRemainder(0);
        List<DivisionStep> steps = new ArrayList<>();
        DivisionStep stepOne = new DivisionStep(7531, 7531);
        steps.add(stepOne);
        divisionResult.setSteps(steps);
        StringBuilder expected = new StringBuilder();
        expected.append("_7531|7531" + System.lineSeparator());
        expected.append(" 7531|----" + System.lineSeparator());
        expected.append(" ----|1" + System.lineSeparator());
        expected.append("    0");
        assertEquals(expected.toString(), formatter.format(divisionResult));
    }

    @Test
    void format_divisioonByZero_errorResultLine() {
        DivisionResult divisionResult = new DivisionResult(24680, 0);
        ArithmeticException thrown = assertThrows(ArithmeticException.class, () -> formatter.format(divisionResult));
        assertEquals("Division by zero", thrown.getMessage());
    }
}
