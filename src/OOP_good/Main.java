package OOP_good;

public class Main {
    public static void main(String[] args) {

        BankAccount ucet = null;
        try {
            ucet = new BankAccount(1000);
            ucet.Deposit(100);
            ucet.Withdraw(500);
            System.out.println(ucet.Balance());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
