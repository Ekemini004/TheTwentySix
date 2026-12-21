
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;


public class AccountTest {


    @Test
    public void testThat_When_Account_IsCreated_AccountBalance_IsZero() {

        Account myAccount = new Account("Ada", "1234");

        Assertions.assertEquals(0, myAccount.getBalance());

    }


    @Test
    public void testThat_When_Money_IsDeposited_AccountBalance_Increases() {

        Account myAccount = new Account("Ada", "1234");

        myAccount.deposit(5000);

        Assertions.assertEquals(5000, myAccount.getBalance());

    }


    @Test
    public void testThat_When_ZeroAmount_IsDeposited_AccountBalance_RemainsUnchanged() {

        Account myAccount = new Account("Ada", "1234");

        myAccount.deposit(0);

        Assertions.assertEquals(0, myAccount.getBalance());

    }


    @Test
    public void testThat_When_NegativeAmount_IsDeposited_InvalidAmountException_IsThrown() {

        Account myAccount = new Account("Ada", "1234");

        Assertions.assertThrows(InvalidAmountException.class, () -> myAccount.deposit(-500));

        Assertions.assertEquals(0, myAccount.getBalance());

    }


    @Test
    public void testThat_When_Money_IsDeposited_MultipleTimes_AccountBalance_IncreasesAccordingly() {

        Account myAccount = new Account("Ada", "1234");

        myAccount.deposit(5000);

        myAccount.deposit(3000);

        Assertions.assertEquals(8000, myAccount.getBalance());

    }


    @Test
    public void testThat_When_Money_IsWithdrawnWithCorrectPIN_AccountBalance_Decreases() {

        Account myAccount = new Account("Ada", "1234");

        myAccount.deposit(5000);

        myAccount.withdraw(2000, "1234");

        Assertions.assertEquals(3000, myAccount.getBalance());

    }


    @Test
    public void testThat_When_Money_IsWithdrawnWithWrongPIN_IncorrectPinException_IsThrown() {

        Account myAccount = new Account("Ada", "1234");

        myAccount.deposit(5000);

        Assertions.assertThrows(IncorrectPinException.class, () -> myAccount.withdraw(2000, "5678"));

        Assertions.assertEquals(5000, myAccount.getBalance());

    }


    @Test
    public void testThat_When_WithdrawalAmount_IsMoreThanAccountBalance_InsufficientBalanceException_IsThrown() {

        Account myAccount = new Account("Ada", "1234");

        myAccount.deposit(3000);

        Assertions.assertThrows(InsufficientBalanceException.class, () -> myAccount.withdraw(5000, "1234"));

        Assertions.assertEquals(3000, myAccount.getBalance());

    }


    @Test
    public void testThat_When_ZeroAmount_IsWithdrawn_AccountBalance_RemainsUnchanged() {

        Account myAccount = new Account("Ada", "1234");

        myAccount.deposit(5000);

        myAccount.withdraw(0, "1234");

        Assertions.assertEquals(5000, myAccount.getBalance());

    }


    @Test
    public void testThat_When_NegativeAmount_IsWithdrawn_InvalidAmountException_IsThrown() {

        Account myAccount = new Account("Ada", "1234");

        myAccount.deposit(5000);

        Assertions.assertThrows(InvalidAmountException.class, () -> myAccount.withdraw(-1000, "1234"));

        Assertions.assertEquals(5000, myAccount.getBalance());

    }

}

