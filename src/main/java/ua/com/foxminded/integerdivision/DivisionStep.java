package ua.com.foxminded.integerdivision;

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

}
