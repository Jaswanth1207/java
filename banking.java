import java.util.Scanner;

class customer{
      String customerName;
      int accountNo;
      int balance;
      int pin;
      customer(String a, int b){
            customerName = a;
            accountNo = b;
            this.pin = 1212;
            this.balance = 5000;
      }
}

public class banking {
      public static void main(String []args){
            Scanner sc = new Scanner(System.in);
            customer x = new customer("Jaswanth", 123456);
            
            System.out.println("Name: " + x.customerName);
            System.out.println("Account No: " + x.accountNo);
            System.out.print("Enter PIN: ");
            int enteredPin = sc.nextInt();
            
            if (enteredPin == x.pin) {
                  System.out.println("Balance: " + x.balance);
                  
                  boolean exit = false;
                  while (!exit) {
                        System.out.println("\n1. Withdraw");
                        System.out.println("2. Deposit");
                        System.out.println("3. Exit");
                        System.out.print("Choose option: ");
                        int choice = sc.nextInt();
                        
                        if (choice == 1) {
                              System.out.print("Enter amount to withdraw: ");
                              int amount = sc.nextInt();
                              if (amount <= x.balance) {
                                    x.balance -= amount;
                                    System.out.println("Withdrawn: " + amount);
                                    System.out.println("New Balance: " + x.balance);
                              } else {
                                    System.out.println("Insufficient balance");
                              }
                        } else if (choice == 2) {
                              System.out.print("Enter amount to deposit: ");
                              int amount = sc.nextInt();
                              x.balance += amount;
                              System.out.println("Deposited: " + amount);
                              System.out.println("New Balance: " + x.balance);
                        } else if (choice == 3) {
                              exit = true;
                              System.out.println("Thank you");
                        } else {
                              System.out.println("Invalid option");
                        }
                  }
            } else {
                  System.out.println("Invalid PIN");
            }
            
            sc.close();
      }
}
