
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;



public class BankAccountTest {
    

 
@Test
    void deposit_shouldIncreasedBalance(){
        BankAccount account = new BankAccount();
        account.balance = 1000.00;
        account.deposit(500.00);
        assertEquals(1500.00, account.getBalance()) ;
    }
@Test
        void withdraw_shouldDecreasedBalance(){
            BankAccount account = new BankAccount();
            account.balance = 2000.00;
            account.withdraw(800.00);
            assertEquals(1200.00, account.getBalance());
        }
 @Test
            void hasSufficientFunds_returnsTrueWhenBalanceIsEnough(){
                BankAccount account = new  BankAccount ();
                account.balance = 3000.00;
                boolean result = account.hasSufficientFunds(1000.00);
                assertTrue(result);

            }
 @Test
                void hasSufficientFunds_returnsTruewhenBalanceIsNotEnough(){
                    BankAccount account = new BankAccount();
                    account.balance = 200.00;
                    boolean results = account.hasSufficientFunds(500.00);
                    assertFalse(results);

                }







            







        } 




    









    

