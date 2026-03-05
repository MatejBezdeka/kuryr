package OOP_good;

public class BankAccount {
    private float balance;
    public float Balance(){ return balance; }
    public void Deposit(float amount) throws Exception { if(amount <= 0) throw new Exception("deposit is negative or 0"); balance += amount;}
    public void Withdraw(float amount) throws Exception{
        if(amount <= 0) throw new Exception("withdraw is negative or 0");
        if (amount > balance) throw new Exception("withdrawing more than allowed");
        balance -= amount;}
    public BankAccount(float amount) throws Exception {
        Deposit(amount);
    }
}
