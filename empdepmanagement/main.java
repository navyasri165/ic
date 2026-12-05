import java.util.Scanner;

 class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {

            System.out.println("\n===== EMPLOYEE DEPARTMENT MANAGEMENT =====");

            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees Department-wise");
            System.out.println("3. Search Employee");
            System.out.println("4. Display Employee and Department Names");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    System.out.println("Select Department:");
                    System.out.println("1. Development");
                    System.out.println("2. Testing");
                    System.out.println("3. Human Resources");

                    int deptChoice = sc.nextInt();

                    String deptName;
                    int deptId;

                    switch (deptChoice) {
                        case 1:
                            deptId = 1;
                            deptName = "Development";
                            break;

                        case 2:
                            deptId = 2;
                            deptName = "Testing";
                            break;

                        case 3:
                            deptId = 3;
                            deptName = "Human Resources";
                            break;

                        default:
                            System.out.println("Invalid department!");
                            break;
                    }

                    if (deptChoice < 1 || deptChoice > 3) {
                        break;
                    }

                    Department department =
                        new Department(deptId, deptName);

                    System.out.println("Select Employee Type:");
                    System.out.println("1. Developer");
                    System.out.println("2. Tester");
                    System.out.println("3. Manager");

                    int type = sc.nextInt();

                    Employee emp;

                    switch (type) {

                        case 1:
                            emp = new Developer(
                                id, name, salary, department);
                            break;

                        case 2:
                            emp = new Tester(
                                id, name, salary, department);
                            break;

                        case 3:
                            emp = new Manager(
                                id, name, salary, department);
                            break;

                        default:
                            System.out.println("Invalid employee type!");
                            break;
                    }

                    if (type < 1 || type > 3) {
                        break;
                    }

                    dao.addEmployee(emp);

                    // Runtime Polymorphism
                    System.out.println("Employee Bonus: " +
                        emp.calculateBonus());

                    break;

                case 2:

                    dao.displayEmployeesByDepartment();
                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    dao.searchEmployee(searchId);
                    break;

                case 4:

                    dao.displayEmployeeDepartments();
                    break;

                case 5:

                    System.out.println("Thank you!");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}