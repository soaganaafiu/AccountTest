import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountTest {

    @Test
    public void accountCreated_withBalanceZero(){

        AccountCreation account = new AccountCreation();

        assertEquals(0, account.getBalance());
    }


    @Test
    public void accountBalanceOfZero_and5kDeposited(){

        AccountCreation account = new AccountCreation();
        assertEquals(0, account.getBalance());

        account.deposit(5_000);
        assertEquals(5_000, account.getBalance());

    }

    @Test
    public void withdrawFromAccountBalance_WhichIs5k(){

        AccountCreation account = new AccountCreation();
        assertEquals(0, account.getBalance());

        account.deposit(5_000);
        assertEquals(5_000, account.getBalance());

        account.withdraw(2_000);
        assertEquals(3_000, account.getBalance());
    }


    @Test
    public void isTheAmountWithdrawnGreaterThanZero(){

        AccountCreation account = new AccountCreation();
        assertEquals(0, account.getBalance());

        account.deposit(5_000);
        assertEquals(5_000, account.getBalance());

        account.withdraw(-2_000);
        assertEquals(5_000, account.getBalance());

    }


    @Test
    public void youCannotwithdrawMoreThanWhatYouHaveInTheAccountBalance() {

        AccountCreation account = new AccountCreation();
        assertEquals(0, account.getBalance());

        account.deposit(5_000);
        assertEquals(5_000, account.getBalance());


        account.withdraw(7_000);
        assertEquals(5_000, account.getBalance());

    }



    @Test
    public void cannotDepositNegativeAmountInTheAccount() {

        AccountCreation account = new AccountCreation();
        assertEquals(0, account.getBalance());

        account.deposit(5_000);
        assertEquals(5_000, account.getBalance());

        account.deposit(-2_000);
        assertEquals(5_000, account.getBalance());

    }


    @Test
    public void canWithdrawMultipleTimesAsLongAsThereIsEnoughMoney() {


        AccountCreation account = new AccountCreation();
        account.deposit(10_000);

        account.withdraw(2_000);
        account.withdraw(3_000);


        assertEquals(5_000, account.getBalance());
    }


    @Test
    public void accountPinHasBeenCreated_andCanBeUsed() {


        AccountCreation account = new AccountCreation();

        account.setPin(1234);

        assertTrue(account.verifyPin(1234));
    }

    @Test
    public void accountCannotAcceptAPinWithLessThanFourDigits() {

        AccountCreation account = new AccountCreation();

        account.setPin(123);

        assertFalse(account.verifyPin(123));
    }


    @Test
    public void accountCannotAcceptAPinWithMoreThanFourDigits() {

        AccountCreation account = new AccountCreation();

        account.setPin(12345);

        assertFalse(account.verifyPin(12345));
    }


    @Test
    public void accountOwnerIsAbleToChangePin() {

        AccountCreation account = new AccountCreation();
        account.setPin(1234);

        account.changePin(1234, 5678);

        assertTrue(account.verifyPin(5678));
        assertFalse(account.verifyPin(1234));
    }


    @Test
    public void accountPinCannotChangeIfTheOtherPinUsedBeforeIsNotCorrect() {

        AccountCreation account = new AccountCreation();
        account.setPin(1234);

        account.changePin(4321, 5678);

        assertTrue(account.verifyPin(1234));
        assertFalse(account.verifyPin(5678));
    }


    @Test
    public void accountPinCannotBeChangedToAnInvalidPin() {

        AccountCreation account = new AccountCreation();
        account.setPin(1234);

        account.changePin(1234, 123);

        assertTrue(account.verifyPin(1234));
    }


}

