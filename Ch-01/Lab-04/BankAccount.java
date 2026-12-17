public class BankAccount {

    private String accountName;
    private double accountBalance;
    private int transactionType;
    private String transactionName;

    public BankAccount(String accountName, double accountBalance, int transactionType) {
        this.accountName = accountName;
        this.accountBalance = accountBalance;
        this.transactionType = transactionType;
        this.transactionName = "BalanceCheck";

        if (transactionType == 1) {
            withdraw();
        } else if (transactionType == 2) {
            deposit();
        }
    }

    public void withdraw() {
        this.transactionType = 1;
        this.transactionName = "Withdraw";
        if (accountBalance >= 500) {
            accountBalance -= 500;
        } else {
            System.out.println("ถอนโหดไปพี่ชาย");
        }
    }

    public void deposit() {
        this.transactionType = 2;
        this.transactionName = "Deposit";
        accountBalance += 500;
    }

    public void displayInfo() {
        System.out.println("Name: " + accountName);
        System.out.println("TransactionType: " + transactionType + " (" + transactionName + ")");
        System.out.println("Balance: " + accountBalance);
    }
}