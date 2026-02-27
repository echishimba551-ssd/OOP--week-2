# ANSWERS
 ## question1
 - string accountNumber
 - string ownerName
 - double balance
 ## question2
 double getbalance()-returns a double
 boolean -hasSufficientfunds(funds)  amount -returns a boolean
 ## question3
 deposit(double amount):
 Return type:void(does not return anything).
 purpose:performs an action by adding money to the account balance.
 getBalance():
 Return type:double(returns the current balance).
 Purpose:provides information about the account balance without changing it.
 ## question4
 -acc2 balance remains k1500.0
 -reason each BankAcount  object maintains its own state(its own balance).Depositing into acc1 only changes acc1 balance;it does not affect acc2.This illustrates object independence in object-orienteed programming.
 ## question 5
 -New creates a new instance (object) of the BankAccount class in memory.
 -It allocates space for the object and calls the class's contructor to initialize it.
 -Without new,acc1 would just be a reference with no actual object behind it.
 ## question 6
 -The dot operater is used to access members of an object.
 -it tells the program on the object refrenced by acc1,call the method deposit with the argument 5000.00.
 ## question 7
 - it tells JUnit that the method following it is a test case.
 - because JUnit would treat the method as a normal helper function and would run it automatically.
 ## question 8
 - it checks weather the expected value(1500.00) is equal to nthe actual value returned by account.getBalance().
 ## question 9
 - it means the deposit () method is not correctly updating the balance .
 - the balance stayed at 1000.0 instead of increasing to 1500.0.


 
 
