public class Animal {
    String name;
    String species;
    int age;
    String healthStatus;

    Animal(String name, String species, int age, String healthStatus) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.healthStatus = healthStatus;
    }

    void displayInfo() {
        System.out.println("Name: " + name + " | Species: " + species +
                           " | Age: " + age + " | Health: " + healthStatus);
    }

    @Override
    public String toString() {
        return name + "," + species + "," + age + "," + healthStatus;
    }

    static Animal fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length == 4) {
            return new Animal(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3]);
        }
        return null;
    }
}
