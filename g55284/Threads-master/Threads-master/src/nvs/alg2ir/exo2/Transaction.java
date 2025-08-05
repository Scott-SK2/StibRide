package nvs.alg2ir.exo2;

public class Transaction extends Thread {

    private final BankAccount account;
    private final int amount;

    public Transaction(BankAccount account, int amount) {
        this.account = account;
        this.amount = amount;
    }

    public void run() {
        /*while (true) {
            account.deposit(amount);
            account.withdraw(amount);
            System.out.println("Solde actuel : " + account.getBalance());
        }*/

        int numberOfThreads = 20;

        for (int i = 0; i < numberOfThreads; i++){
            account.deposit(amount);
            account.withdraw(amount);
            System.out.println("Solde actuel : " + account.getBalance());
            try {
                sleep(7110);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}