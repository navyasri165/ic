import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccountDAO dao = new BankAccountDAO();

        while (true) {

            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Search Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Calculate Interest");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.println("1. Savings Account");
                    System.out.println("2. Current Account");

                    System.out.print("Choose Account Type: ");
                    int type = sc.nextInt();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    BankAccount account = null;

                    if (type == 1) {
                        account = new SavingsAccount(id, name, balance);
                    } else if (type == 2) {
                        account = new CurrentAccount(id, name, balance);
                    } else {
                        System.out.println("Invalid account type!");
                        break;
                    }

                    if (balance < 0) {
                        System.out.println("Invalid initial balance!");
                        break;
                    }

                    if (dao.insertAccount(account)) {
                        System.out.println("Account created successfully!");
                    } else {
                        System.out.println("Account creation failed!");
                    }

                    break;

                case 2:

                    System.out.print("Enter Account ID: ");
                    id = sc.nextInt();

                    account = dao.getAccountById(id);

                    if (account != null) {
                        displayAccount(account);
                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Account ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    if (dao.deposit(id, depositAmount)) {

                        System.out.println("Deposit successful!");

                        account = dao.getAccountById(id);
                        displayAccount(account);

                    } else {
                        System.out.println("Deposit failed! Check account ID and amount.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Account ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    if (dao.withdraw(id, withdrawAmount)) {

                        System.out.println("Withdrawal successful!");

                        account = dao.getAccountById(id);
                        displayAccount(account);

                    } else {

                        account = dao.getAccountById(id);

                        if (account == null) {
                            System.out.println("Account not found!");
                        } else if (withdrawAmount <= 0) {
                            System.out.println("Enter a valid amount!");
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                    }

                    break;

                case 5:

                    System.out.print("Enter Account ID: ");
                    id = sc.nextInt();

                    account = dao.getAccountById(id);

                    if (account != null) {

                        System.out.println("Account Type: " + account.getAccountType());
                        System.out.println("Calculated Interest: " +
                                account.calculateInterest());

                    } else {
                        System.out.println("Account not found!");
                    }

                    break;

                case 6:

                    System.out.println("Thank you for using Banking System!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }

    public static void displayAccount(BankAccount account) {

        System.out.println("\n----- ACCOUNT DETAILS -----");

        System.out.println("Account ID: " + account.getAccountId());
        System.out.println("Customer Name: " + account.getCustomerName());
        System.out.println("Account Type: " + account.getAccountType());
        System.out.println("Balance: " + account.getBalance());
    }
}