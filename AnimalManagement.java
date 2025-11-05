import java.io.*;
import java.util.*;

public class AnimalManagement {

    public void addAnimal(Scanner sc) {
        try {
            System.out.print("Enter Animal Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Animal Type: ");
            String type = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Section: ");
            String section = sc.nextLine();

            try (FileWriter fw = new FileWriter("animals.txt", true)) {
                fw.write("Animal Name: " + name + "\n");
                fw.write("Type: " + type + "\n");
                fw.write("Age: " + age + "\n");
                fw.write("Section: " + section + "\n");
                fw.write("-------------------------\n");
                System.out.println("✅ Animal added successfully!");
            }
        } catch (IOException e) {
            System.out.println("⚠ Error writing to animals.txt");
        }
    }

    public void viewAnimals() {
        System.out.println("\n--- Animal List ---");
        try (BufferedReader br = new BufferedReader(new FileReader("animals.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("⚠ Error reading animals.txt or file not found!");
        }
    }

    public void removeAnimal(Scanner sc) {
        System.out.print("Enter animal name to remove: ");
        String removeName = sc.nextLine();

        File inputFile = new File("animals.txt");
        File tempFile = new File("temp.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            boolean skipBlock = false;

            while ((line = reader.readLine()) != null) {
                if (line.contains("Animal Name: " + removeName)) {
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
            System.out.println("✅ Animal removed (if found).");

        } catch (IOException e) {
            System.out.println("⚠ Error removing animal!");
        }
    }
}
