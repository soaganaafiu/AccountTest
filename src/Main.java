import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();
        Scanner input = new Scanner(System.in);

        String bankApp = """
        =============================================
                    WELCOME TO OUR BANK
        =============================================

                    1. Create Account
                    2. Check Balance
                    3. Deposit
                    4. Withdraw
                    5. Change PIN
                    6. Transfer Money
                    7. Exit

        =============================================
        """;

        int userChoice = 0;

        while (userChoice != 7) {

            System.out.println(bankApp);
            System.out.print("Enter your choice: ");
            userChoice = input.nextInt();
            input.nextLine();

            switch (userChoice) {

                case 1 -> {
                    System.out.println("\nCreate Account");

                    System.out.print("Enter your name: ");
                    String name = input.nextLine();

                    System.out.print("Create a four-digit PIN: ");
                    int pin = input.nextInt();

                    AccountCreation account = bank.createAccount(name, pin);

                    if (account != null) {
                        System.out.println("Account created successfully!");
                        System.out.println("Account Name: " + bank.getAccountName(account));
                    } else {
                        System.out.println("Account creation failed. Check your name and PIN.");
                    }
                }

                case 2 -> {
                    System.out.println("\nCheck Balance");

                    System.out.print("Enter your account position: ");
                    int accountIndex = input.nextInt();

                    System.out.print("Enter your PIN: ");
                    int pin = input.nextInt();

                    AccountCreation account = bank.getAccount(accountIndex - 1);

                    if (account != null && account.verifyPin(pin)) {
                        System.out.println("Your balance is: " + account.getBalance());
                    } else {
                        System.out.println("Invalid account position or PIN.");
                    }
                }

                case 3 -> {
                    System.out.println("\nDeposit");

                    System.out.print("Enter your account position: ");
                    int accountIndex = input.nextInt();

                    AccountCreation account = bank.getAccount(accountIndex - 1);

                    if (account != null) {

                        System.out.print("Enter amount to deposit: ");
                        int amount = input.nextInt();

                        account.deposit(amount);

                        System.out.println("Deposit completed.");

                    } else {
                        System.out.println("Account not found.");
                    }
                }

                case 4 -> {
                    System.out.println("\nWithdraw");

                    System.out.print("Enter your account position: ");
                    int accountIndex = input.nextInt();

                    System.out.print("Enter your PIN: ");
                    int pin = input.nextInt();

                    AccountCreation account = bank.getAccount(accountIndex - 1);

                    if (account != null && account.verifyPin(pin)) {

                        System.out.print("Enter amount to withdraw: ");
                        int amount = input.nextInt();

                        account.withdraw(amount);

                        System.out.println("Withdrawal request completed.");

                    } else {
                        System.out.println("Invalid account position or PIN.");
                    }
                }

                case 5 -> {
                    System.out.println("\nChange PIN");

                    System.out.print("Enter your account position: ");
                    int accountIndex = input.nextInt();

                    AccountCreation account = bank.getAccount(accountIndex - 1);

                    if (account != null) {

                        System.out.print("Enter your old PIN: ");
                        int oldPin = input.nextInt();

                        System.out.print("Enter your new PIN: ");
                        int newPin = input.nextInt();

                        account.changePin(oldPin, newPin);

                        System.out.println("PIN change request completed.");

                    } else {
                        System.out.println("Account not found.");
                    }
                }

                case 6 -> {
                    System.out.println("\nTransfer Money");

                    System.out.print("Enter your account position: ");
                    int senderIndex = input.nextInt();

                    System.out.print("Enter receiver's account position: ");
                    int receiverIndex = input.nextInt();

                    System.out.print("Enter your PIN: ");
                    int pin = input.nextInt();

                    AccountCreation sender = bank.getAccount(senderIndex - 1);
                    AccountCreation receiver = bank.getAccount(receiverIndex - 1);

                    if (sender != null && receiver != null) {

                        System.out.print("Enter amount to transfer: ");
                        int amount = input.nextInt();

                        boolean successful = bank.transfer(sender, receiver, amount, pin);

                        if (successful) {
                            System.out.println("Transfer successful.");
                        } else {
                            System.out.println("Transfer failed. Check your details and balance.");
                        }

                    } else {
                        System.out.println("Sender or receiver account not found.");
                    }
                }

                case 7 -> System.out.println("Thank you for banking with us.");

                default -> System.out.println("Invalid choice. Please try again.");
            }
        }

    }
}