package nvs.alg2ir.exo2;

public class BankAccount {

    private int balance;

    public BankAccount(int balance){
        this.balance = balance;
    }

    public synchronized void deposit(int amount){
        balance += amount;
        System.out.println("Dépôt de " + amount + ", nouveau solde : " + balance);
    }

    public synchronized void withdraw(int amount){
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Retrait de " + amount + ", nouveau solde : " + balance);
        } else {
            System.out.println("Tentative de retrait de " + amount + " échouée. Solde insuffisant.");
        }
    }

    public synchronized int getBalance(){
        return balance;
    }
}