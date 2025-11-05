import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AnimalManagement am = new AnimalManagement();
        ZookeeperManagement zm = new ZookeeperManagement();

        while (true) {
            System.out.println("\n--- Zoo Management System ---");
            System.out.println("1. Animal Management");
            System.out.println("2. Zookeeper Management");
            System.out.println("3. Visitor Entry & Fee");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.println("\n--- Animal Management ---");
                    System.out.println("1. Add Animal");
                    System.out.println("2. View Animals");
                    System.out.println("3. Remove Animal");
                    System.out.print("Enter your choice: ");
                    int c1 = sc.nextInt();
                    sc.nextLine();

                    switch (c1) {
                        case 1 -> am.addAnimal(sc);
                        case 2 -> am.viewAnimals();
                        case 3 -> am.removeAnimal(sc);
                        default -> System.out.println("Invalid choice!");
                    }
                }
                case 2 -> {
                    System.out.println("\n--- Zookeeper Management ---");
                    System.out.println("1. Add Zookeeper");
                    System.out.println("2. View Zookeepers");
                    System.out.println("3. Remove Zookeeper");
                    System.out.print("Enter your choice: ");
                    int c2 = sc.nextInt();
                    sc.nextLine();

                    switch (c2) {
                        case 1 -> zm.addZookeeper(sc);
                        case 2 -> zm.viewZookeepers();
                        case 3 -> zm.removeZookeeper(sc);
                        default -> System.out.println("Invalid choice!");
                    }
                }
                case 3 -> {
                    System.out.print("\nEnter visitor name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter visiting time in hours: ");
                    int hours = sc.nextInt();
                    int amount = hours * 50; // ₹50 per hour
                    System.out.println("\nVisitor: " + name);
                    System.out.println("Visiting Time: " + hours + " hour(s)");
                    System.out.println("Total Amount: ₹" + amount);
                }
                case 4 -> {
                    System.out.println("Exiting... Thank you for visiting the Zoo!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
