public class accountTest4 {
    public static void main(String[] args) {
        System.out.println("========================================");
        
        // Test case 1: Nasabah 11hms
        SavingsAccount sa0001 = new SavingsAccount();
        sa0001.name = "Raihan";
        sa0001.balance = 199000.0;
        sa0001.interestRate = 0.02;
        
        sa0001.displayCustomer();
        System.out.println();
        
        sa0001.deposit(55000);
        System.out.println();

        System.out.println("Total Bunga perbulan : Rp " + sa0001.calcInterest());
        System.out.println();

        sa0001.withdraw(130000);

        System.out.println("\n");

        Bond bond1 = new Bond();
        bond1.name = "Raihan";  
        bond1.balance = sa0001.balance;
        bond1.setTermAndRate(36);
        for (int i = 0; i < 3; i++) {
            System.out.println("Bulan " + (i + 1) + ":");
            bond1.earnInterest();
            System.out.println();
        }

        System.out.println("========================================\n");
        
        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.name = "bagas";
        sa0002.balance = 50000.0;
        sa0002.interestRate = 0.20;
        
        sa0002.displayCustomer();
        System.out.println();
        
        sa0002.deposit(40000);
        System.out.println();
        
        // Menampilkan bunga
        System.out.println("Total Bunga perbulan : Rp " + sa0002.calcInterest());
        System.out.println();
        
        sa0002.withdraw(100000);

        System.out.println("\n");

        Bond bond2 = new Bond();
        bond2.name = "Raihan";  
        bond2.balance = sa0002.balance;
        bond2.setTermAndRate(36);
        for (int i = 0; i < 3; i++) {
            System.out.println("Bulan " + (i + 1) + ":");
            bond1.earnInterest();
            System.out.println();
        }

        System.out.println("========================================\n");
        
        // Test case 3: Nasabah Ahmed
        SavingsAccount sa0003 = new SavingsAccount();
        sa0003.name = "ratu";
        sa0003.balance = 600000.0;
        sa0003.interestRate = 0.20;
        
        sa0003.displayCustomer();
        System.out.println();
        
        sa0003.deposit(40000);
        System.out.println();
        
        // Menampilkan bunga
        System.out.println("Total Bunga perbulan : Rp " + sa0003.calcInterest());
        System.out.println();
        
        sa0003.withdraw(120000);

        System.out.println("\n");

        Bond bond3 = new Bond();
        bond3.name = "Raihan";  
        bond3.balance = sa0003.balance;
        bond3.setTermAndRate(36);
        for (int i = 0; i < 3; i++) {
            System.out.println("Bulan " + (i + 1) + ":");
            bond1.earnInterest();
            System.out.println();
        }

        System.out.println("========================================");

        
    }
}