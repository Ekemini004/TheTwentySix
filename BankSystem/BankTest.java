
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;


public class BankTest {


    @Test
    public void testThat_When_AccountIsCreated_AccountIsSuccessfullyAddedToBank() {

        Bank myBank = new Bank();

        myBank.createAccount("Ada", "1234");

        Assertions.assertEquals(1, myBank.getNumberOfAccounts());

    }


    @Test
    public void testThat_When_MultipleAccountsAreCreated_EachAccountHasDifferentAccountNumber() {

        Bank myBank = new Bank();

        Account firstAccount = myBank.createAccount("Ada", "1234");

        Account secondAccount = myBank.createAccount("Tola", "5678");

        Assertions.assertNotEquals(firstAccount.getAccountNumber(), secondAccount.getAccountNumber());

    }


    @Test
    public void testThat_When_AccountIsSearchedUsingAccountNumber_CorrectAccountIsReturned() {

        Bank myBank = new Bank();

        Account createdAccount = myBank.createAccount("Ada", "1234");

        Account foundAccount = myBank.findAccount(createdAccount.getAccountNumber());

        Assertions.assertEquals(createdAccount, foundAccount);

    }


    @Test
    public void testThat_When_AccountDoesNotExist_AccountNotFoundExceptionIsThrown() {

        Bank myBank = new Bank();

        Assertions.assertThrows(AccountNotFoundException.class, () -> myBank.findAccount("9999"));

    }


    @Test
    public void testThat_When_BalanceIsCheckedWithCorrectPIN_AccountBalanceIsReturned() {

        Bank myBank = new Bank();

        Account myAccount = myBank.createAccount("Ada", "1234");

        myAccount.deposit(5000);

        int accountBalance = myBank.checkBalance(myAccount.getAccountNumber(), "1234");

        Assertions.assertEquals(5000, accountBalance);

    }


    @Test
    public void testThat_When_BalanceIsCheckedWithWrongPIN_IncorrectPinExceptionIsThrown() {

        Bank myBank = new Bank();

        Account myAccount = myBank.createAccount("Ada", "1234");

        Assertions.assertThrows(IncorrectPinException.class, () -> myBank.checkBalance(myAccount.getAccountNumber(), "5678"));

    }


    @Test
    public void testThat_When_MoneyIsTransferred_ReceiverBalanceIncreasesAndSenderBalanceDecreases() {

        Bank myBank = new Bank();

        Account senderAccount = myBank.createAccount("Ada", "1234");

        Account receiverAccount = myBank.createAccount("Tola", "5678");

        senderAccount.deposit(10000);

        myBank.transferMoney(senderAccount.getAccountNumber(), receiverAccount.getAccountNumber(), 4000, "1234");

        Assertions.assertEquals(6000, senderAccount.getBalance());

        Assertions.assertEquals(4000, receiverAccount.getBalance());

    }


    @Test
    public void testThat_When_TransferAmountIsNegative_InvalidAmountExceptionIsThrown() {

        Bank myBank = new Bank();

        Account senderAccount = myBank.createAccount("Ada", "1234");

        Account receiverAccount = myBank.createAccount("Tola", "5678");

        senderAccount.deposit(10000);

        Assertions.assertThrows(InvalidAmountException.class, () -> myBank.transferMoney(senderAccount.getAccountNumber(), receiverAccount.getAccountNumber(), -2000, "1234"));

        Assertions.assertEquals(10000, senderAccount.getBalance());

        Assertions.assertEquals(0, receiverAccount.getBalance());

    }


    @Test
    public void testThat_When_SenderHasInsufficientBalance_InsufficientBalanceExceptionIsThrown() {

        Bank myBank = new Bank();

        Account senderAccount = myBank.createAccount("Ada", "1234");

        Account receiverAccount = myBank.createAccount("Tola", "5678");

        senderAccount.deposit(3000);

        Assertions.assertThrows(InsufficientBalanceException.class, () -> myBank.transferMoney(senderAccount.getAccountNumber(), receiverAccount.getAccountNumber(), 5000, "1234"));

        Assertions.assertEquals(3000, senderAccount.getBalance());

        Assertions.assertEquals(0, receiverAccount.getBalance());

    }


    @Test
    public void testThat_When_WrongPINIsUsedForTransfer_IncorrectPinExceptionIsThrown() {

        Bank myBank = new Bank();

        Account senderAccount = myBank.createAccount("Ada", "1234");

        Account receiverAccount = myBank.createAccount("Tola", "5678");

        senderAccount.deposit(10000);

        Assertions.assertThrows(IncorrectPinException.class, () -> myBank.transferMoney(senderAccount.getAccountNumber(), receiverAccount.getAccountNumber(), 4000, "9999"));

        Assertions.assertEquals(10000, senderAccount.getBalance());

        Assertions.assertEquals(0, receiverAccount.getBalance());

    }


    @Test
    public void testThat_When_ReceiverAccountDoesNotExist_AccountNotFoundExceptionIsThrown() {

        Bank myBank = new Bank();

        Account senderAccount = myBank.createAccount("Ada", "1234");

        senderAccount.deposit(10000);

        Assertions.assertThrows(AccountNotFoundException.class, () -> myBank.transferMoney(senderAccount.getAccountNumber(), "9999", 4000, "1234"));

        Assertions.assertEquals(10000, senderAccount.getBalance());

    }


    @Test
    public void testThat_When_MoneyIsTransferredToSameAccount_IllegalArgumentExceptionIsThrown() {

        Bank myBank = new Bank();

        Account myAccount = myBank.createAccount("Ada", "1234");

        myAccount.deposit(10000);

        Assertions.assertThrows(IllegalArgumentException.class, () -> myBank.transferMoney(myAccount.getAccountNumber(), myAccount.getAccountNumber(), 4000, "1234"));

        Assertions.assertEquals(10000, myAccount.getBalance());

    }

}

