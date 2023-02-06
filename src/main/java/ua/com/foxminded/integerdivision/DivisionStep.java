package ua.com.foxminded.integerdivision;

import java.util.Objects;

public class DivisionStep {

    private int incompleteDividend;
    private int multiplication;

    public DivisionStep(int incompleteDividend, int multiplication) {
        this.incompleteDividend = incompleteDividend;
        this.multiplication = multiplication;
    }

    public int getIncompleteDividend() {
        return incompleteDividend;
    }

    public int getMultiplication() {
        return multiplication;
    }

    @Override
    public int hashCode() {
        return Objects.hash(incompleteDividend, multiplication);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        DivisionStep other = (DivisionStep) obj;
        return incompleteDividend == other.incompleteDividend && multiplication == other.multiplication;
    }

}
