import java.util.ArrayList;

public class Bank {

    private ArrayList<AccountCreation> accounts = new ArrayList<>();
    private ArrayList<String> accountNames = new ArrayList<>();


    public int getNumberOfAccounts() {

        return accounts.size();

    }


    public void createAccount() {

        AccountCreation account = new AccountCreation();

        accounts.add(account);
        accountNames.add("");

    }


    public AccountCreation createAccount(String name, int pin) {

        if (name == null || name.trim().isEmpty()) {
            return null;
        }

        if (pin < 1000 || pin > 9999) {
            return null;
        }

        AccountCreation account = new AccountCreation();

        account.setPin(pin);

        accounts.add(account);
        accountNames.add(name);

        return account;

    }


    public AccountCreation getAccount(int index) {

        if (index >= 0 && index < accounts.size()) {

            return accounts.get(index);

        }

        return null;

    }


    public String getAccountName(AccountCreation account) {

        for (int index = 0; index < accounts.size(); index++) {

            if (accounts.get(index) == account) {
                return accountNames.get(index);
            }

        }

        return null;

    }


    public boolean transfer(AccountCreation sender, AccountCreation receiver, int amount, int pin) {

        if (!accounts.contains(sender) || !accounts.contains(receiver)) {
            return false;
        }

        if (sender == receiver) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (!sender.verifyPin(pin)) {
            return false;
        }

        if (sender.getBalance() < amount) {
            return false;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        return true;

    }

}