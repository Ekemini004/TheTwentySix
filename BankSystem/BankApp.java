
import java.util.Scanner;

public class BankApp {


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Bank myBank = new Bank();

        boolean exit = false;


        while (!exit) {

            String bankMenu = """

                    ==============================
                         WELCOME TO WISDOM BANK
                    ==============================

                    Please select an option:

                    1. Create Account
                    2. Check Balance
                    3. Deposit Money
                    4. Withdraw Money
                    5. Transfer Money
                    6. Exit

                    """;


            System.out.println(bankMenu);

            System.out.print("Enter your choice: ");

            String choice = input.nextLine();


            switch (choice) {

                case "1": {

                    System.out.print("Enter your account name: ");

                    String accountName = input.nextLine();


                    System.out.print("Create your PIN: ");

                    String pin = input.nextLine();


                    Account newAccount = myBank.createAccount(accountName, pin);


                    System.out.println("Account successfully created!");

                    System.out.println("Account name: " + newAccount.getAccountName());

                    System.out.println("Account number: " + newAccount.getAccountNumber());

                    System.out.println("Account balance: " + newAccount.getBalance());

                    break;

                }


                case "2": {

                    try {

                        System.out.print("Enter your account number: ");

                        String accountNumber = input.nextLine();


                        System.out.print("Enter your PIN: ");

                        String pin = input.nextLine();


                        int accountBalance = myBank.checkBalance(accountNumber, pin);


                        System.out.println("Your account balance is: " + accountBalance);

                    } catch (AccountNotFoundException | IncorrectPinException error) {

                        System.out.println(error.getMessage());

                    }

                    break;

                }


                case "3": {

                    try {

                        System.out.print("Enter your account number: ");

                        String accountNumber = input.nextLine();


                        Account foundAccount = myBank.findAccount(accountNumber);


                        System.out.print("Enter the amount you want to deposit: ");

                        int amount = Integer.parseInt(input.nextLine());


                        foundAccount.deposit(amount);


                        System.out.println("Deposit successful!");

                        System.out.println("Your new balance is: " + foundAccount.getBalance());

                    } catch (AccountNotFoundException | InvalidAmountException error) {

                        System.out.println(error.getMessage());

                    } catch (NumberFormatException error) {

                        System.out.println("Please enter a valid whole number.");

                    }

                    break;

                }


                case "4": {

                    try {

                        System.out.print("Enter your account number: ");

                        String accountNumber = input.nextLine();


                        Account foundAccount = myBank.findAccount(accountNumber);


                        System.out.print("Enter your PIN: ");

                        String pin = input.nextLine();


                        System.out.print("Enter the amount you want to withdraw: ");

                        int amount = Integer.parseInt(input.nextLine());


                        foundAccount.withdraw(amount, pin);


                        System.out.println("Withdrawal successful!");

                        System.out.println("Your new balance is: " + foundAccount.getBalance());

                    } catch (AccountNotFoundException | IncorrectPinException |
                             InsufficientBalanceException | InvalidAmountException error) {

                        System.out.println(error.getMessage());

                    } catch (NumberFormatException error) {

                        System.out.println("Please enter a valid whole number.");

                    }

                    break;

                }


                case "5": {

                                       } catch (NumberFormatException error) {

                        System.out.println("Please enter a valid whole number.");

                    } catch (AccountNotFoundException | IncorrectPinException |
                             InsufficientBalanceException | InvalidAmountException |
                             IllegalArgumentException error) {

                        System.out.println(error.getMessage());

                    }

                case "6": {

                    exit = true;

                    System.out.println("Thank you for banking with us!");

                    break;

                }


                default: {

                    System.out.println("Invalid option. Please select an option from 1 to 6.");

                }

            }

        }

    }

}

