package nvs.alg2ir.exo1;

public class DeadLock {
    public static void main(String[] args) {
        Ressource1 ressourceA = new Ressource1("Ressource1");
        Ressource2 ressourceB = new Ressource2("Ressource2");

        Thread thread1 = new Thread(new MyThread1(ressourceA, ressourceB));
        Thread thread2 = new Thread(new MyThread2(ressourceA, ressourceB));

        thread1.start();
        thread2.start();
    }
}
