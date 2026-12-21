
import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> arrayOfAccounts = new ArrayList<>();

    private int accountNumberCounter = 1001;


    public Account createAccount(String accountName, String pin) {

        String accountNumber = String.valueOf(accountNumberCounter);

        Account newAccount = new Account(accountName, pin, accountNumber);

        arrayOfAccounts.add(newAccount);

        accountNumberCounter++;

        return newAccount;

    }


    public Account findAccount(String accountNumber) {

        for (int accountIndex = 0; accountIndex < arrayOfAccounts.size(); accountIndex++) {

            Account currentAccount = arrayOfAccounts.get(accountIndex);

            if (currentAccount.getAccountNumber().equals(accountNumber)) {
                return currentAccount;
            }

        }

        throw new AccountNotFoundException("Account not found");

    }


    public int checkBalance(String accountNumber, String pin) {

        Account foundAccount = findAccount(accountNumber);

        foundAccount.validatePin(pin);

        return foundAccount.getBalance();

    }


    public void transferMoney(String senderAccountNumber, String receiverAccountNumber, int amount, String pin) {

        if (amount < 0) {
            throw new InvalidAmountException("Transfer amount cannot be negative");
        }

        if (senderAccountNumber.equals(receiverAccountNumber)) {
            throw new IllegalArgumentException("Cannot transfer money to the same account");
        }

        Account senderAccount = findAccount(senderAccountNumber);

        Account receiverAccount = findAccount(receiverAccountNumber);

        senderAccount.withdraw(amount, pin);

        receiverAccount.deposit(amount);

    }


    public int getNumberOfAccounts() {
        return arrayOfAccounts.size();
    }

}

