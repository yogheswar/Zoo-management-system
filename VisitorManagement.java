import java.io.*;
import java.util.*;

public class VisitorManagement {
    private static final String FILE_NAME = "visitors.txt";
    private ArrayList<Visitor> visitors = new ArrayList<>();

    public VisitorManagement() {
        loadVisitorsFromFile();
    }

    private void loadVisitorsFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                Visitor v = Visitor.fromString(line);
                if (v != null)
                    visitors.add(v);
            }
        } catch (IOException e) {
            System.out.println("(No visitor records found, starting fresh)");
        }
    }

    private void saveVisitorsToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            pw.println("Name,Age,VisitingTime,TicketPrice");
            for (Visitor v : visitors) {
                pw.println(v.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving visitor data!");
        }
    }

    private double calculateTicketPrice(String visitingTime) {
        visitingTime = visitingTime.toLowerCase();
        switch (visitingTime) {
            case "morning": return 100.0;
            case "afternoon": return 150.0;
            case "evening": return 120.0;
            default: return 100.0;
        }
    }

    public void addVisitor(Scanner sc) {
        System.out.print("Enter Visitor Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Visiting Time (Morning/Afternoon/Evening): ");
        String visitingTime = sc.nextLine();

        double price = calculateTicketPrice(visitingTime);
        visitors.add(new Visitor(name, age, visitingTime, price));
        saveVisitorsToFile();
        System.out.println("✅ Visitor added! Ticket Price: ₹" + price);
    }

    public void viewVisitors() {
        if (visitors.isEmpty()) {
            System.out.println("No visitors found!");
        } else {
            System.out.printf("%-10s %-5s %-12s %-10s%n", "Name", "Age", "VisitingTime", "TicketPrice");
            for (Visitor v : visitors) {
                v.displayInfo();
            }
        }
    }

    public void removeVisitor(Scanner sc) {
        System.out.print("Enter Visitor Name to Remove: ");
        String name = sc.nextLine();
        boolean removed = visitors.removeIf(v -> v.name.equalsIgnoreCase(name));
        if (removed) {
            saveVisitorsToFile();
            System.out.println("✅ Visitor removed!");
        } else {
            System.out.println("❌ Visitor not found!");
        }
    }
}
