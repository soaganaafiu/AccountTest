import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    public void testThatBankIsCreatedAndThereIsNoAccountInIt() {

        Bank bank = new Bank();

        assertEquals(0, bank.getNumberOfAccounts());

    }


    @Test
    public void testThatAnAccountCanBeCreatedInBank() {

        Bank bank = new Bank();

        bank.createAccount();

        assertEquals(1, bank.getNumberOfAccounts());

    }


    @Test
    public void testThatMultipleAccountsCanBeCreatedInBank() {

        Bank bank = new Bank();

        for (int index = 0; index < 3; index++) {
            bank.createAccount();
        }

        assertEquals(3, bank.getNumberOfAccounts());

    }


    @Test
    public void testThatEveryAccountHasAnOwnerName() {

        Bank bank = new Bank();

        AccountCreation account = bank.createAccount("Naafiu", 1234);

        assertEquals("Naafiu", bank.getAccountName(account));

    }


    @Test
    public void testThatEveryAccountHasItsOwnBalance() {

        Bank bank = new Bank();

        AccountCreation firstAccount = bank.createAccount("Naafiu", 1234);
        AccountCreation secondAccount = bank.createAccount("Ola", 5678);

        firstAccount.deposit(5000);

        assertEquals(5000, firstAccount.getBalance());
        assertEquals(0, secondAccount.getBalance());

    }


    @Test
    public void testThatMoneyCanBeTransferredFromOneAccountToAnother() {

        Bank bank = new Bank();

        AccountCreation firstAccount = bank.createAccount("Naafiu", 1234);
        AccountCreation secondAccount = bank.createAccount("Ola", 5678);

        firstAccount.deposit(10000);

        boolean transfer = bank.transfer(firstAccount, secondAccount, 3000, 1234);

        assertTrue(transfer);
        assertEquals(7000, firstAccount.getBalance());
        assertEquals(3000, secondAccount.getBalance());

    }


    @Test
    public void testThatMoneyCannotBeTransferredWithWrongPin() {

        Bank bank = new Bank();

        AccountCreation firstAccount = bank.createAccount("Naafiu", 1234);
        AccountCreation secondAccount = bank.createAccount("Ola", 5678);

        firstAccount.deposit(10000);

        boolean transfer = bank.transfer(firstAccount, secondAccount, 3000, 9999);

        assertFalse(transfer);
        assertEquals(10000, firstAccount.getBalance());
        assertEquals(0, secondAccount.getBalance());

    }


    @Test
    public void testThatMoneyCannotBeTransferredToAnAccountThatDoesNotExist() {

        Bank bank = new Bank();

        AccountCreation firstAccount = bank.createAccount("Naafiu", 1234);
        AccountCreation secondAccount = new AccountCreation();

        firstAccount.deposit(10000);

        boolean transfer = bank.transfer(firstAccount, secondAccount, 3000, 1234);

        assertFalse(transfer);
        assertEquals(10000, firstAccount.getBalance());

    }


    @Test
    public void testThatMoneyCannotBeTransferredFromAnAccountThatDoesNotExist() {

        Bank bank = new Bank();

        AccountCreation firstAccount = new AccountCreation();
        AccountCreation secondAccount = bank.createAccount("Ola", 5678);

        boolean transfer = bank.transfer(firstAccount, secondAccount, 3000, 1234);

        assertFalse(transfer);
        assertEquals(0, secondAccount.getBalance());

    }


    @Test
    public void testThatAccountCannotTransferMoreThanItsBalance() {

        Bank bank = new Bank();

        AccountCreation firstAccount = bank.createAccount("Naafiu", 1234);
        AccountCreation secondAccount = bank.createAccount("Ola", 5678);

        firstAccount.deposit(5000);

        boolean transfer = bank.transfer(firstAccount, secondAccount, 7000, 1234);

        assertFalse(transfer);
        assertEquals(5000, firstAccount.getBalance());
        assertEquals(0, secondAccount.getBalance());

    }


    @Test
    public void testThatAccountCannotTransferNegativeAmount() {

        Bank bank = new Bank();

        AccountCreation firstAccount = bank.createAccount("Naafiu", 1234);
        AccountCreation secondAccount = bank.createAccount("Ola", 5678);

        firstAccount.deposit(5000);

        boolean transfer = bank.transfer(firstAccount, secondAccount, -2000, 1234);

        assertFalse(transfer);
        assertEquals(5000, firstAccount.getBalance());
        assertEquals(0, secondAccount.getBalance());

    }


    @Test
    public void testThatAccountCannotTransferZeroAmount() {

        Bank bank = new Bank();

        AccountCreation firstAccount = bank.createAccount("Naafiu", 1234);
        AccountCreation secondAccount = bank.createAccount("Ola", 5678);

        firstAccount.deposit(5000);

        boolean transfer = bank.transfer(firstAccount, secondAccount, 0, 1234);

        assertFalse(transfer);
        assertEquals(5000, firstAccount.getBalance());

    }


    @Test
    public void testThatAccountCannotTransferMoneyToItself() {

        Bank bank = new Bank();

        AccountCreation account = bank.createAccount("Naafiu", 1234);

        account.deposit(5000);

        boolean transfer = bank.transfer(account, account, 2000, 1234);

        assertFalse(transfer);
        assertEquals(5000, account.getBalance());

    }


    @Test
    public void testThatAccountCanTransferItsEntireBalance() {

        Bank bank = new Bank();

        AccountCreation firstAccount = bank.createAccount("Naafiu", 1234);
        AccountCreation secondAccount = bank.createAccount("Ola", 5678);

        firstAccount.deposit(5000);

        boolean transfer = bank.transfer(firstAccount, secondAccount, 5000, 1234);

        assertTrue(transfer);
        assertEquals(0, firstAccount.getBalance());
        assertEquals(5000, secondAccount.getBalance());

    }


    @Test
    public void testThatBankCannotCreateAccountWithInvalidPin() {

        Bank bank = new Bank();

        AccountCreation account = bank.createAccount("Naafiu", 123);

        assertNull(account);
        assertEquals(0, bank.getNumberOfAccounts());

    }


    @Test
    public void testThatBankCannotCreateAccountWithoutOwnerName() {

        Bank bank = new Bank();

        AccountCreation account = bank.createAccount("", 1234);

        assertNull(account);
        assertEquals(0, bank.getNumberOfAccounts());

    }

}