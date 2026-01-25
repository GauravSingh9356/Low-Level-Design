package Deadlock;

public class BankAccount {
    private int balance;
    private final String name;
    private final int bankAccountId;

    public BankAccount(String name, int balance, int bankAccountId) {
        this.balance = balance;
        this.name = name;
        this.bankAccountId = bankAccountId;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public int getBankAccountId() {
        return bankAccountId;
    }


    synchronized public void deposit(int amount) {
        this.balance+=amount;
    }

    synchronized public void withDraw(int amount) {
        this.balance-=amount;
    }
}
