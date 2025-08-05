package nvs.alg2ir.exo1;

public class MyThread2 implements Runnable{
    private final Ressource1 ressourceA;
    private final Ressource2 ressourceB;

    public MyThread2(Ressource1 ressourceA, Ressource2 ressourceB) {
        this.ressourceA = ressourceA;
        this.ressourceB = ressourceB;
    }

    @Override
    public void run() {
        synchronized (ressourceB) {
            System.out.println("Tâche 2: Verrouillé RessourceB");

            try {
                Thread.sleep(100); // Pause
            } catch (InterruptedException e) {}

            System.out.println("Tâche 2: En attente de RessourceA");
            synchronized (ressourceA) {
                System.out.println("Tâche 2: Verrouillé RessourceB et RessourceA");
            }
        }
    }
}
