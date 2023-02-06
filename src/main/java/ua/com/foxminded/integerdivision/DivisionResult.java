package ua.com.foxminded.integerdivision;

import java.util.List;
import java.util.Objects;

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

    @Override
    public int hashCode() {
        return Objects.hash(dividend, divisor, quotient, remainder, steps);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        DivisionResult other = (DivisionResult) obj;
        return dividend == other.dividend && divisor == other.divisor && quotient == other.quotient
                && remainder == other.remainder && steps.equals(other.steps);
    }

}
