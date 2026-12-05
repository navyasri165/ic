public abstract class BankAccount {

    private int accountId;
    private String customerName;
    private double balance;

    // Constructor
    public BankAccount(int accountId, String customerName, double balance) {

        this.accountId = accountId;
        this.customerName = customerName;
        this.balance = balance;
    }

    // Getters
    public int getAccountId() {
        return accountId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Abstract methods
    public abstract double calculateInterest();

    public abstract String getAccountType();
}