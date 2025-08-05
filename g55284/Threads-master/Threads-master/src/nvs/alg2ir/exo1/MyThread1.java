package nvs.alg2ir.exo1;

public class MyThread1 implements Runnable{
    private final Ressource1 ressourceA;
    private final Ressource2 ressourceB;

    public MyThread1(Ressource1 ressourceA, Ressource2 ressourceB) {
        this.ressourceA = ressourceA;
        this.ressourceB = ressourceB;
    }

    @Override
    public void run() {
        synchronized (ressourceA) {
            System.out.println("Tâche 1: Verrouillé RessourceA");

            try {
                Thread.sleep(100); // Pause
            } catch (InterruptedException e) {}

            System.out.println("Tâche 1: En attente de RessourceB");
            synchronized (ressourceB) {
                System.out.println("Tâche 1: Verrouillé RessourceA et RessourceB");
            }
        }
    }
}

