import java.util.LinkedHashSet;

public class StudentNameManager {

    private LinkedHashSet<String> names;

    // Constructor
    public StudentNameManager(LinkedHashSet<String> names) {

        this.names = names;
    }

    // Display all names
    public void displayNames() {

        System.out.println("\nStudent Names:");

        for (String name : names) {

            System.out.println(name);
        }
    }

    // Search student name
    public void searchName(String name) {

        if (names.contains(name)) {

            System.out.println(name + " Found!");

        } else {

            System.out.println(name + " Not Found!");
        }
    }

    // Add new name
    public void addName(String name) {

        if (names.add(name)) {

            System.out.println("Name Added Successfully!");

        } else {

            System.out.println("Duplicate Name! Not Added.");
        }
    }

    // Remove name
    public void removeName(String name) {

        if (names.remove(name)) {

            System.out.println("Name Removed Successfully!");

        } else {

            System.out.println("Name Not Found!");
        }
    }

    // Count unique names
    public void displayCount() {

        System.out.println("Total Unique Names: " + names.size());
    }
}