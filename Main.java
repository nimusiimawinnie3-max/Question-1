public class Main {
    public static void main(String[] args) {
        Customer c = new Customer("John Doe");
        SavingsAccount sa = new SavingsAccount("SA001", 1000, 5);
        CurrentAccount ca = new CurrentAccount("CA001", 500, 200);
        
        c.addAccount(sa);
        c.addAccount(ca);
        
        sa.addInterest();
        ca.withdraw(600); // 500 balance, 200 overdraft. 600 withdrawal allowed.
        
        System.out.println(sa.generateStatement());
        System.out.println(ca.generateStatement());
        System.out.println("Total Worth: " + c.totalWorth());
    }
}
