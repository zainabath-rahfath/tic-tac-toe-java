
import java.util.Scanner;


public class Bankmanage {
    static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args){

    //JAVA BANKING PROGRAM FOR BEGINNERS
//DECLARE VARIABLES System.out.println("******************");

     //Scanner scanner = new Scanner(System.in);
     double balance=10.99;
     boolean isRunning=true;
     
     int choice; 
     
     //DISPLAY MENU

    while(isRunning){
     System.out.println("******************");
     System.out.println("BANKING PROGRAM");
     System.out.println("1.Show balance"); 
     System.out.println("2.deposit");
     System.out.println("3.withdraw");
     System.out.println("4.exit");
     System.out.println("******************");


      System.out.println("Enter your choice:");
      choice=scanner.nextInt();

 //GRT AND PROCESS USER CHOICE
      switch(choice){
         case 1 ->  showBalance(balance);
            
         case 2 ->   balance=balance+deposit();
         case 3 ->  balance=balance-withdraw(balance);
         case 4 -> {isRunning=false;
                   exit();
         }
         default -> System.out.println("invalid");
      }
    

    }
    //1
        scanner.close();
    }
    //balance
    static void showBalance(double balance){
        System.out.printf("%.2f",balance);
    
    }

    //deposit
    static double deposit(){

        double amount;
        System.out.print("enter an amount to be deposited:");
        amount=scanner.nextDouble();


        if(amount<0){
            System.out.println("amount cant be negative");
            return 0;
        }
        else{
            return amount;
        }


    }
   // withdraw
    static double withdraw(double balance){
           double amount;
           System.out.print("enter how much to withdraw:");
           amount=scanner.nextDouble();
           if(amount>balance){
            System.out.println("out of balance");
           }
           else if(amount<0){
             System.out.println("negative cant be withdrawned");
           }
           else{
            return amount;

           }
           return amount;
        }
   

    //exit message 
    static void exit(){
        System.out.println("thankyou");
    }
}



