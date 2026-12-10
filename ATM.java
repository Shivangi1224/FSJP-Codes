import java.util.*;
import java.io.*;
import java.lang.*;

public class ATM {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter initial balance = ");
        double balance = Double.parseDouble(br.readLine());

        boolean exit = false;

        while(!exit){
            System.out.println("---------------------ATM MACHINE---------------------");
            System.out.println("1. Withdrawal of amount");
            System.out.println("2. Deposit of amount");
            System.out.println("3. Statement of balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice = ");
            int choice = Integer.parseInt(br.readLine());
            System.out.println("-----------------------------------------------------");

            if(choice == 1){
                System.out.print("Enter amount to be withdrawn = ");
                double withdraw = Double.parseDouble(br.readLine());
                if(SecureCheck(balance, withdraw)){
                    balance = balance - withdraw;
                    System.out.println("Amount withdrawn successfully");
                    System.out.println("Current balance = " + balance);
                }
                else{
                    System.out.println("Insufficient balance!, Please enter a valid amount");
                    System.out.println("Current balance is " + balance);
                }
            }
            else if(choice == 2){
                System.out.print("Enter amount to be deposited = ");
                double deposit = Double.parseDouble(br.readLine());
                balance = balance + deposit;
                System.out.println(deposit + " amount deposited successfully!");
                System.out.println("Current balance " + balance);

            }
            else if(choice == 3){
                System.out.println("Your balance is " + balance);
            }
            else if(choice == 4){
                System.out.println("Exiting........");
                System.out.println("Thank you. Please remember to take your card, cash, and receipt.");
                exit = true;
            }
            else{
                System.out.println("ENTER A VALID CHOICE!");
            }
        }
    }

    static boolean SecureCheck(double balance, double withdraw){
        if(balance < withdraw){
            return false;
        }
        return true;
    }
}