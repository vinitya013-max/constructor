import java.util.Scanner;

 

class BankAccount{
    String name;
    int accNo;
    double balance;
    static int count = 1000;
    Scanner sc=new Scanner(System.in);
    BankAccount(){
        name ="N/O";
        accNo = 0;
        balance =0;
        System.out.println("Default constructor Called");
    } 
    void AddData(){
        System.out.println("Enter your name:");
        this.name=sc.nextLine();
        System.out.println("Enter Account number =:");
        this.accNo=sc.nextInt();
        System.out.println("Enter your Current Balnece =:");
        this.balance=sc.nextDouble();
    }
      void deposit() {
        System.out.println("Enter ammount for diposite:");
        int amount=sc.nextInt();
        this.balance += amount;
        System.out.println(amount + " deposited.="+this.balance);
    }
      void withdraw() {
           System.out.println("Enter ammount for widthrae=w:");
        int amount=sc.nextInt();
        if (amount > this.balance) {
            System.out.println("Insufficient Balance!");
        } else {
            this.balance -= amount;
            System.out.println(amount + " withdrawn."+this.balance);
        }
    }
     void display() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Name: " + this.name);
        System.out.println("Account No: " + this.accNo);
        System.out.println("Balance: " + this.balance);
    }
}  
     class BankSystem  {
        public static void main(String[] args){

            BankAccount acc2 = new BankAccount();
            BankAccount acc3 = new BankAccount();
            acc2.AddData();        
            acc2.deposit();
            acc2.withdraw();
            acc2.display();
        }
    }
