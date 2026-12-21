
public class Account {

    private String accountName;
    private String accountNumber;
    private int balance = 0;
    private final String PIN;


    public Account(String accountName, String pin) {

        this.accountName = accountName;
        this.accountNumber = "1000";
        this.PIN = pin;

    }


    public Account(String accountName, String pin, String accountNumber) {

        this.accountName = accountName;
        this.accountNumber = accountNumber;
        this.PIN = pin;

    }


    public String getAccountName() {
        return accountName;
    }


    public String getAccountNumber() {
        return accountNumber;
    }


    public int getBalance() {
        return balance;
    }


    public void validatePin(String pin) {

        if (!this.PIN.equals(pin)) {
            throw new IncorrectPinException("Incorrect PIN entered");
        }

    }


    public void deposit(int amount) {

        if (amount < 0) {
            throw new InvalidAmountException("Deposit amount cannot be negative");
        }

        if (amount > 0) {
            balance += amount;
        }

    }


    public void withdraw(int amount, String pin) {

        if (amount < 0) {
            throw new InvalidAmountException("Withdrawal amount cannot be negative");
        }

        if (amount > 0) {

            validatePin(pin);

            if (balance < amount) {
                throw new InsufficientBalanceException("Insufficient account balance");
            }

            balance -= amount;

        }

    }

}

