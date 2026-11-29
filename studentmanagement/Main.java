import java.util.LinkedHashSet;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        // Retrieve names from MySQL
        LinkedHashSet<String> names = dao.getStudentNames();

        // Pass names to manager
        StudentNameManager manager =
            new StudentNameManager(names);

        int choice;

        do {

            System.out.println("\n===== STUDENT NAME MANAGEMENT =====");

            System.out.println("1. Display Student Names");
            System.out.println("2. Search Student Name");
            System.out.println("3. Add Student Name");
            System.out.println("4. Remove Student Name");
            System.out.println("5. Display Unique Name Count");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    manager.displayNames();

                    break;

                case 2:

                    System.out.print("Enter Student Name: ");

                    String searchName = sc.nextLine();

                    manager.searchName(searchName);

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");

                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");

                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");

                    String department = sc.nextLine();

                    // First insert into database
                    dao.insertStudent(id, name, department);

                    // Then add to LinkedHashSet
                    manager.addName(name);

                    break;

                case 4:

                    System.out.print("Enter Name to Remove: ");

                    String removeName = sc.nextLine();

                    manager.removeName(removeName);

                    break;

                case 5:

                    manager.displayCount();

                    break;

                case 6:

                    System.out.println("Exiting Application...");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}