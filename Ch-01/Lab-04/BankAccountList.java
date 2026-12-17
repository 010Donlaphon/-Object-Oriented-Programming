public class BankAccountList {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("Yong", 2000, 1);
        BankAccount account2 = new BankAccount("Ohm", 4000, 2);
        BankAccount account3 = new BankAccount("Phet", 3000, 0);

        account1.displayInfo();
        System.out.println("-------------------");
        account2.displayInfo();
        System.out.println("-------------------");
        account3.displayInfo();
    }
}
