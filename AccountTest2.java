public class AccountTest2 {
    public static void main(String[] args){
        SavingAccount2 sa1 = new SavingAccount2();

        System.out.println("Affan");
        sa1.name = "Affan";
        sa1.deposit(5000);
        sa1.balance += sa1.calcInterest();
        sa1.withdraw(200);
        System.out.println("saldo setelah : "+sa1.balance);

        SavingAccount2 sa2 = new SavingAccount2();

        System.out.println("Arya");
        sa2.name = "Arya";
        sa2.deposit(10000);
        sa2.balance += sa2.calcInterest();
        sa2.withdraw(500);
        System.out.println("saldo setelah : "+sa2.balance);

    }//end class AccountTest
}