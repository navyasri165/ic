import java.util.Scanner;

 class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Interface reference, implementation object
        ResultOperations operations = new ResultDAO();

        // ResultDAO-specific methods
        ResultDAO dao = (ResultDAO) operations;

        int choice;

        do {

            System.out.println("\n===== STUDENT EXAMINATION MANAGEMENT =====");

            System.out.println("1. Insert Result");
            System.out.println("2. Retrieve Results By Student ID");
            System.out.println("3. Update Marks");
            System.out.println("4. Display Students Above 80");
            System.out.println("5. Display Average Marks");
            System.out.println("6. Display Highest Marks");
            System.out.println("7. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Enter marks between 0 and 100!");
                        break;
                    }

                    StudentResult student =
                        new StudentResult(id, name, subject, marks);

                    operations.insertResult(student);

                    break;

                case 2:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    operations.retrieveResults(searchId);

                    break;

                case 3:

                    System.out.print("Enter Result ID: ");
                    int resultId = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();

                    dao.updateMarks(resultId, newMarks);

                    break;

                case 4:

                    dao.displayAbove80();

                    break;

                case 5:

                    dao.displayAverageMarks();

                    break;

                case 6:

                    dao.displayHighestMarks();

                    break;

                case 7:

                    System.out.println("Exiting Application...");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}