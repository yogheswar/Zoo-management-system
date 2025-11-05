import java.io.*;
import java.util.*;

public class ZookeeperManagement {

    public void addZookeeper(Scanner sc) {
        try {
            System.out.print("Enter Zookeeper Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Section: ");
            String section = sc.nextLine();

            try (FileWriter fw = new FileWriter("zookeepers.txt", true)) {
                fw.write("Zookeeper Name: " + name + "\n");
                fw.write("Age: " + age + "\n");
                fw.write("Section: " + section + "\n");
                fw.write("-------------------------\n");
                System.out.println("✅ Zookeeper added successfully!");
            }
        } catch (IOException e) {
            System.out.println("⚠ Error writing to zookeepers.txt");
        }
    }

    public void viewZookeepers() {
        System.out.println("\n--- Zookeeper List ---");
        try (BufferedReader br = new BufferedReader(new FileReader("zookeepers.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("⚠ Error reading zookeepers.txt or file not found!");
        }
    }

    public void removeZookeeper(Scanner sc) {
        System.out.print("Enter zookeeper name to remove: ");
        String removeName = sc.nextLine();

        File inputFile = new File("zookeepers.txt");
        File tempFile = new File("tempz.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            boolean skipBlock = false;

            while ((line = reader.readLine()) != null) {
                if (line.contains("Zookeeper Name: " + removeName)) {
                    skipBlock = true;
                }
                if (!skipBlock) {
                    writer.write(line + System.lineSeparator());
                }
                if (line.equals("-------------------------")) {
                    skipBlock = false;
                }
            }
            inputFile.delete();
            tempFile.renameTo(inputFile);
            System.out.println("✅ Zookeeper removed (if found).");

        } catch (IOException e) {
            System.out.println("⚠ Error removing zookeeper!");
        }
    }
}
