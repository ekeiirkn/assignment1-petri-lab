public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // Normal cases
        Microbe a = new Microbe("A", "Blue");
        check("short constructor", a.getEnergy() == 50 && a.getSize() == 1 && a.isAlive());
        check("rename", a.setName("Ann") && a.getName().equals("Ann"));
        check("round up", a.setSize(1.5) && a.metabolism() == 5);
        PetriDish dish = new PetriDish("Test", 5);
        Microbe b = new Microbe("B", "Gold", 84, 1);
        dish.add(a);
        dish.add(new Microbe("C", "Blue", 1, 1));
        dish.add(b);
        check("tick", dish.tick() == 1 && dish.getTickNumber() == 1);
        Microbe child = dish.get(3);
        check("odd energy split", b.getEnergy() == 40 && child != null && child.getEnergy() == 40);
        check("daughter", child != null && child.getName().equals("B-g2")
                && child.getGeneration() == 2 && child.getSpecies().equals("Gold"));
        check("living only", dish.countAlive() == 3 && dish.averageEnergy() == 125.0 / 3);
        check("stable removal", dish.removeDead() == 1 && dish.getCount() == 3
                && dish.get(0) == a && dish.get(1) == b && dish.get(2) == child);
        dish.feedAll(10);
        check("feeding", a.getEnergy() == 55 && b.getEnergy() == 50);

        // Boundary cases
        check("maximum food", a.eat(Integer.MAX_VALUE) && a.getEnergy() == 100);
        Microbe zero = new Microbe("Z", "Blue", 0, 0.5);
        check("zero starts alive", zero.isAlive() && zero.getEnergy() == 0 && zero.getSize() == 0.5);
        zero.live();
        check("death", !zero.isAlive() && !zero.eat(4) && zero.getEnergy() == 0);
        Microbe edge = new Microbe("E", "Gold", 79, 10);
        check("below threshold", edge.divide() == null && edge.metabolism() == 30);
        check("at threshold", edge.eat(1) && edge.canDivide());
        PetriDish full = new PetriDish("Full", 1);
        check("empty dish", full.strongest() == null && full.averageEnergy() == 0.0);
        full.add(new Microbe("F", "Blue", 83, 1));
        check("full dish", full.tick() == 0 && full.get(0).getEnergy() == 40 && !full.add(a));
        PetriDish tie = new PetriDish("Tie", 2);
        tie.add(b);
        tie.add(child);
        check("first wins tie", tie.strongest() == b);

        // Invalid cases
        Microbe bad = new Microbe(" ", null, 101, Double.NaN);
        check("default strings", bad.getName().equals("microbe") && bad.getSpecies().equals("unknown"));
        check("default numbers", bad.getEnergy() == 50 && bad.getSize() == 1);
        check("reject NaN", !bad.setSize(Double.NaN) && bad.getSize() == 1);
        check("reject blank", !a.setName("  ") && a.getName().equals("Ann"));
        check("reject food", !b.eat(-1) && b.getEnergy() == 50);
        check("reject null", !dish.add(null) && dish.getCount() == 3);
        check("invalid index", dish.get(-1) == null && dish.get(3) == null);
        PetriDish fallback = new PetriDish(null, 101);
        check("dish defaults", fallback.getCapacity() == 10 && fallback.getLabel().equals("dish"));
        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }
}
