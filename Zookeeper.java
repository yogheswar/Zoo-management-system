public class Zookeeper {
    String name;
    int age;
    String section;
    String status;

    Zookeeper(String name, int age, String section, String status) {
        this.name = name;
        this.age = age;
        this.section = section;
        this.status = status;
    }

    void displayInfo() {
        System.out.println("Name: " + name + " | Age: " + age +
                           " | Section: " + section + " | Status: " + status);
    }

    @Override
    public String toString() {
        return name + "," + age + "," + section + "," + status;
    }

    static Zookeeper fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 4) {
            return new Zookeeper(parts[0], Integer.parseInt(parts[1]), parts[2], parts[3]);
        }
        return null;
    }
}
