public class Account {
    private string accountNumber;
    private double balance;

    public Account(string accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
     public boolean withdraw(double amount) {
        if(balance>=amount){
            balance-=amount;
            return true;
        }
        return false;
     }
     public void deposit(double amount) {
        balance+=amount;
     }

     public string getAccountNumber() {
        return accountNumber;
     }
     public double getBalance() {
        return balance;
     }
}