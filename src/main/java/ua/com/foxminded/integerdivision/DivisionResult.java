package ua.com.foxminded.integerdivision;

import java.util.List;

public class DivisionResult {

    private int dividend;
    private int divisor;
    private int quotient;
    private int remainder;
    private List<DivisionStep> steps;

    public DivisionResult(int dividend, int divisor) {
        this.dividend = dividend;
        this.divisor = divisor;
    }

    public int getDividend() {
        return dividend;
    }

    public int getDivisor() {
        return divisor;
    }

    public void setQuotient(int quotient) {
        this.quotient = quotient;
    }

    public void setRemainder(int remainder) {
        this.remainder = remainder;
    }

    public int getQuotient() {
        return quotient;
    }

    public int getRemainder() {
        return remainder;
    }

    public void setSteps(List<DivisionStep> steps) {
        this.steps = steps;
    }

    public List<DivisionStep> getSteps() {
        return steps;
    }

    public boolean equalTo(Object anObject) {
        if (this == anObject) {
            return true;
        }
        if (anObject instanceof DivisionResult) {
            DivisionResult anotherDivisionResult = (DivisionResult) anObject;
            if (dividend == anotherDivisionResult.dividend && divisor == anotherDivisionResult.divisor
                    && quotient == anotherDivisionResult.quotient && remainder == anotherDivisionResult.remainder
                    && steps.equals(anotherDivisionResult.steps)) {
                    return true;
            }
        }
        return false;
    }

}
