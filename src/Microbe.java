public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;
    public Microbe(String name, String species, int energy, double size) {
        this.generation = 1;
        this.alive = true;

    }
}