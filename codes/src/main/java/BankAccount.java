public class BankAccount {
    String accountNumber;
    String ownerName;
    double balance;

    void deposit(double amount) {
        balance = balance + amount;
    }

        void withdraw(double amount) {
            balance = balance - amount;
        }


            double getBalance() {
                return balance;
            }


                boolean hasSufficientFunds(double amount) {
                    return  balance >= amount;
                }

                


                    void printstatement() {
                        System.out.println("Account: " + accountNumber);
                        System.out.println("Owner: " + ownerName);
                        System.out.println("Balance: K"  + balance);
                        System.out.println("---------------------");

                    }

                    }
                

                
            


        


    
    

