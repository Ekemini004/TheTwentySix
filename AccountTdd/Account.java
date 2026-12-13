public class Account {

    private String accountName;
    private int balance = 0;
    private final String PIN;

    public static void main(String[] args){

    }


    public Account(String accountName, String pin){

        this.accountName = accountName;
        this.PIN = pin;
    }


    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {

        if (amount > 0) {
            balance += amount;
        }

    }

    public void withdraw(int amount, String pin) {

        if (amount > 0 && balance >= amount) {
           try {
               if(pin.equals(this.PIN)){
                   balance -= amount;
               }
           } catch (Exception wrongPin) {
               throw new RuntimeException(wrongPin);
           }

        }

    }

}