package nvs.alg2ir.exo1;

public class Ressource1 {

    private String name;
    public Ressource1(String name) {
        this.name = name;
    }

    public synchronized void show() {
        System.out.println("My object: thread " + name + " in show");
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
        }
        System.out.println("My object: thread  " + name + " out show");
    }
}
