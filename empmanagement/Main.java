
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {

            System.out.println("\n===== EMPLOYEE SALARY MANAGEMENT =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Salary");
            System.out.println("4. Increment Salary by Percentage");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    Employee emp = new Employee(
                        id, name, designation, salary, department
                    );

                    dao.insertEmployee(emp);
                    break;

                case 2:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    Employee result = dao.getEmployeeById(searchId);

                    if (result != null) {
                        System.out.println("\nEmployee Details:");
                        System.out.println("ID: " + result.getEmployeeId());
                        System.out.println("Name: " + result.getEmployeeName());
                        System.out.println("Designation: " + result.getDesignation());
                        System.out.println("Salary: " + result.getSalary());
                        System.out.println("Department: " + result.getDepartment());
                    } else {
                        System.out.println("Employee not found!");
                    }
                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = sc.nextDouble();

                    dao.updateSalary(updateId, newSalary);

                    Employee updated = dao.getEmployeeById(updateId);

                    if (updated != null) {
                        System.out.println("Updated Salary: "
                                           + updated.getSalary());
                    }
                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int percentageId = sc.nextInt();

                    System.out.print("Enter Increment Percentage: ");
                    double percentage = sc.nextDouble();

                    dao.updateSalary(percentageId, percentage, true);

                    Employee incremented =
                        dao.getEmployeeById(percentageId);

                    if (incremented != null) {
                        System.out.println("Updated Salary: "
                                           + incremented.getSalary());
                    }
                    break;

                case 5:

                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
