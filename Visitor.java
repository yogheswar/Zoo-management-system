public class Visitor {
    String name;
    int age;
    String visitingTime;
    double ticketPrice;

    public Visitor(String name, int age, String visitingTime, double ticketPrice) {
        this.name = name;
        this.age = age;
        this.visitingTime = visitingTime;
        this.ticketPrice = ticketPrice;
    }

    @Override
    public String toString() {
        return name + "," + age + "," + visitingTime + "," + ticketPrice;
    }

    public static Visitor fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 4) {
            return new Visitor(parts[0], Integer.parseInt(parts[1]), parts[2], Double.parseDouble(parts[3]));
        }
        return null;
    }

    public void displayInfo() {
        System.out.printf("%-10s %-5d %-12s ₹%-6.2f%n", name, age, visitingTime, ticketPrice);
    }
}
