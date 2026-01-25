package Deadlock;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TransferTask implements Runnable {
    private final BankAccount from;
    private final BankAccount to;
    private final int amount;

    public TransferTask(BankAccount from, BankAccount to, int amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
    }
    @Override
    public void run() {
        List<BankAccount> bankAccounts = new ArrayList<>(List.of(from, to));
        bankAccounts.sort((A, B) -> Integer.compare(A.getBankAccountId(), B.getBankAccountId()));
        System.out.println(bankAccounts.get(0).getBankAccountId() +" " + bankAccounts.get(1).getBankAccountId());
        synchronized (bankAccounts.get(0)) {
            System.out.println("Starting transfer of amount. " + Thread.currentThread().getName());
            synchronized (bankAccounts.get(1)) {
                from.withDraw(amount);
                to.deposit(amount);
                System.out.println("Amount got transferred.");
            }
        }
    }
}
