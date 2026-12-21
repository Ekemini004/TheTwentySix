
import java.util.ArrayList;

public class InstallmentPlan {

    private int planId;
    private int numberOfInstallments;


    public InstallmentPlan(int planId, int numberOfInstallments) {

        if (numberOfInstallments <= 0) {
            throw new IllegalArgumentException("Number of installments must be greater than zero");
        }

        this.planId = planId;
        this.numberOfInstallments = numberOfInstallments;

    }


    public int getPlanId() {
        return planId;
    }


    public int getNumberOfInstallments() {
        return numberOfInstallments;
    }


    public ArrayList<Double> createInstallments(double totalRent) {

        if (totalRent <= 0) {
            throw new IllegalArgumentException("Total rent must be greater than zero");
        }


        ArrayList<Double> arrayOfInstallments = new ArrayList<>();

        double installmentAmount = totalRent / numberOfInstallments;

        for (int installmentIndex = 0; installmentIndex < numberOfInstallments; installmentIndex++) {

            arrayOfInstallments.add(installmentAmount);

        }

        return arrayOfInstallments;

    }

}

