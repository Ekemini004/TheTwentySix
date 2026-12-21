
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.ArrayList;


public class InstallmentPlanTest {


    @Test
    public void testThat_When_InstallmentPlanIsCreated_PlanIdIsCorrect() {

        InstallmentPlan myInstallmentPlan = new InstallmentPlan(1, 4);

        Assertions.assertEquals(1, myInstallmentPlan.getPlanId());

    }


    @Test
    public void testThat_When_InstallmentPlanIsCreated_NumberOfInstallmentsIsCorrect() {

        InstallmentPlan myInstallmentPlan = new InstallmentPlan(1, 4);

        Assertions.assertEquals(4, myInstallmentPlan.getNumberOfInstallments());

    }


    @Test
    public void testThat_When_InstallmentPlanIsCreatedWithZeroInstallments_IllegalArgumentExceptionIsThrown() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> new InstallmentPlan(1, 0));

    }


    @Test
    public void testThat_When_InstallmentPlanIsCreatedWithNegativeInstallments_IllegalArgumentExceptionIsThrown() {

        Assertions.assertThrows(IllegalArgumentException.class, () -> new InstallmentPlan(1, -4));

    }


    @Test
    public void testThat_When_InstallmentsAreCreated_TotalRentIsDividedAccordingly() {

        InstallmentPlan myInstallmentPlan = new InstallmentPlan(1, 4);

        ArrayList<Double> arrayOfInstallments = myInstallmentPlan.createInstallments(120000);

        Assertions.assertEquals(4, arrayOfInstallments.size());

        Assertions.assertEquals(30000.0, arrayOfInstallments.get(0));

        Assertions.assertEquals(30000.0, arrayOfInstallments.get(1));

        Assertions.assertEquals(30000.0, arrayOfInstallments.get(2));

        Assertions.assertEquals(30000.0, arrayOfInstallments.get(3));

    }


    @Test
    public void testThat_When_TotalRentIsZero_IllegalArgumentExceptionIsThrown() {

        InstallmentPlan myInstallmentPlan = new InstallmentPlan(1, 4);

        Assertions.assertThrows(IllegalArgumentException.class, () -> myInstallmentPlan.createInstallments(0));

    }


    @Test
    public void testThat_When_TotalRentIsNegative_IllegalArgumentExceptionIsThrown() {

        InstallmentPlan myInstallmentPlan = new InstallmentPlan(1, 4);

        Assertions.assertThrows(IllegalArgumentException.class, () -> myInstallmentPlan.createInstallments(-120000));

    }

}

