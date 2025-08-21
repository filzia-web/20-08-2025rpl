public class AccountTestt {
    public static void main(String[] args) {
        SavingsAccount sa0001 = new SavingsAccount();
        sa0001.balance = 5000;
        sa0001.name = "Filzia";
        sa0001.deposit(1000);
        sa0001.balance += sa0001.calclInterest();
        sa0001.balance += 0.5;
        sa0001.displayCusstomer();
        SavingsAccount sa0002 = new SavingsAccount();
        sa0002.balance = 10000;
        sa0002.name = "Yumna";
        sa0002.deposit(2000);
        sa0002.balance += sa0002.calclInterest();
        sa0002.balance += 1.0;
        sa0002.displayCusstomer();  
    }
}
