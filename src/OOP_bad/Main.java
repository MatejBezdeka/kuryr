package OOP_bad;

public class Main {
    public static void main(String[] args) {
        BankAccount ucet = new BankAccount();
        ucet.balance = -100000;
        System.out.println(ucet.balance);
    }
}