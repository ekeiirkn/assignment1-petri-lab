public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Lab A", 12);
        dish.add(new Microbe("Olzhas", "Blue", 93, 1.0));
        dish.add(new Microbe("Tiny", "Gold", 68, 0.5));
        dish.add(new Microbe("Max", "Blue", 6, 2.0));
        dish.add(new Microbe("Luna", "Gold", 42, 1.5));
        dish.add(new Microbe("Bob", "Blue"));

        Microbe invalid = new Microbe("", "Blue", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        for (int step = 1; step <= 8; step++) {
            if (step == 3) dish.feedAll(20);
            int births = dish.tick();
            dish.printReport();
            System.out.println("Births: " + births + " | Dead removed: " + dish.removeDead());
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
