import java.util.Scanner;

public class AccountTest2 {
   /**
    * @param args
    */
   public static void main(String[] args){
      Scanner input = new Scanner(System. in);
      System.out.println("=== Bank walking ===");
      SavingAcc sa1 = new SavingAcc();
      sa1.name = "zizi" ;
      sa1.balance = 1000;
      sa1.InterestRate = 0.03; //3% per tahun
      sa1.displaycustomer();
      sa1.deposit(500);
      sa1.withdraw(700);
      sa1.calcInterest(); // tambahkan bunga 

      System.out.println();

      SavingAcc sa2 = new  SavingAcc();
      sa2.name = "zidni";
      sa2.balance = 10000;
      sa2.InterestRate = 0.03 ;  // 3% per tahun

      sa2.displaycustomer();;
      sa2.deposit(500);
      sa2.withdraw(7000);
      sa2.calcInterest(); // tambahkan bunga


     System.out.println("Tabungan anda");
     SavingAcc e1= new SavingAcc ();
     e1.name = "gita";
     e1.balance = 500;

}
}


