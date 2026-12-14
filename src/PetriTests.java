public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // NORMAL
        Microbe m = new Microbe("Bob", "E.coli", 60, 1.0);
        check("eat adds food", m.eat(10) && m.getEnergy() == 70);
        check("metabolism of size 1.0 is 3", m.metabolism() == 3);
        Microbe parent = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe daughter = parent.divide();
        check("divide halves energy", parent.getEnergy() == 45 && daughter.getEnergy() == 45);
        check("daughter name and generation", daughter.getName().equals("Bob-g2") && daughter.getGeneration() == 2);

        // BOUNDARY
        Microbe full = new Microbe("Full", "E.coli", 95, 1.0);
        full.eat(50);
        check("energy is capped at 100", full.getEnergy() == 100);
        Microbe zero = new Microbe("Zero", "E.coli", 0, 1.0);
        check("energy 0 is valid and alive", zero.getEnergy() == 0 && zero.isAlive());
        zero.live();
        check("dies after live at energy 0", !zero.isAlive() && zero.getEnergy() == 0);
        check("size 0.5 is accepted", new Microbe("A", "B", 50, 0.5).getSize() == 0.5);
        PetriDish small = new PetriDish("Small", 1);
        small.add(new Microbe("A", "X"));
        check("full dish rejects add", !small.add(new Microbe("B", "X")));

        // INVALID
        Microbe bad = new Microbe("", null, 500, -3);
        check("invalid constructor values replaced", bad.getName().equals("microbe")
                && bad.getSpecies().equals("unknown") && bad.getEnergy() == 50 && bad.getSize() == 1.0);
        check("blank name rejected", !m.setName("   ") && m.getName().equals("Bob"));
        check("NaN size rejected", !m.setSize(Double.NaN) && m.getSize() == 1.0);
        Microbe hungry = new Microbe("H", "X", 10, 1.0);
        check("huge food does not overflow", hungry.eat(Integer.MAX_VALUE) && hungry.getEnergy() == 100);
        check("negative food rejected", !hungry.eat(-5));
        check("bad capacity becomes 10", new PetriDish(null, 0).getCapacity() == 10);
        check("get out of range returns null", small.get(5) == null);

        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}