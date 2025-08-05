package nvs.alg2ir.exo2;

public class Test {

    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000); // Initialiser avec un solde

       // for (int i = 0; i < numberOfThreads; i++) {
            Transaction transaction = new Transaction(account, 100); // Chaque transaction ajoute puis retire 100
            transaction.start();
        //}
    }
}
