import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Member");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Available Books");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String bookName = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    Book book = new Book(
                            bookId, bookName, author, copies);

                    dao.addBook(book);
                    break;

                case 2:

                    dao.viewBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();

                    dao.searchBook(bookId);
                    break;

                case 4:

                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Member Name: ");
                    String memberName = sc.nextLine();

                    System.out.println("1. Student Member");
                    System.out.println("2. Faculty Member");

                    System.out.print("Choose Member Type: ");
                    int type = sc.nextInt();

                    LibraryMember member = null;

                    if (type == 1) {

                        member = new StudentMember(
                                memberId, memberName);

                    } else if (type == 2) {

                        member = new FacultyMember(
                                memberId, memberName);

                    } else {

                        System.out.println("Invalid member type!");
                        break;
                    }

                    dao.registerMember(member);
                    break;

                case 5:

                    System.out.print("Enter Member ID: ");
                    memberId = sc.nextInt();

                    System.out.print("Enter Member Type (1.Student / 2.Faculty): ");
                    type = sc.nextInt();

                    if (type == 1) {
                        member = new StudentMember(memberId, "");
                    } else if (type == 2) {
                        member = new FacultyMember(memberId, "");
                    } else {
                        System.out.println("Invalid member type!");
                        break;
                    }

                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();

                    dao.issueBook(member, bookId);
                    break;

                case 6:

                    System.out.print("Enter Member ID: ");
                    memberId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    bookId = sc.nextInt();

                    dao.returnBook(memberId, bookId);
                    break;

                case 7:

                    dao.viewAvailableBooks();
                    break;

                case 8:

                    System.out.println("Thank you for using Library Management System!");

                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
}