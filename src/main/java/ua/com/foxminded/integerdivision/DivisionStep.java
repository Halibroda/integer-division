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
    
    public boolean equals(Object anObject) {
        if (this == anObject) {
            return true;
        }
        if (anObject instanceof DivisionStep) {
            DivisionStep anotherDivisionStep = (DivisionStep) anObject;
            if (incompleteDividend == anotherDivisionStep.incompleteDividend &&
                    multiplication == anotherDivisionStep.multiplication) {
                return true;
            }
        }
        return false;
    }

}
