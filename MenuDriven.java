import java.util.*;
import java.io.*;
import java.lang.*;


class MenuDriven{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        boolean isRunning = true;
        while(isRunning){
            System.out.println("----------MENU----------");
            System.out.println("1. Check if zero");
            System.out.println("2. Count number of digits");
            System.out.println("3. All equal?");
            System.out.println("4. Exit");
            System.out.print("Enter your choice =  ");
            int choice = Integer.parseInt(br.readLine());

            if(choice == 1){
                System.out.print("Enter a number = ");
                double num = Double.parseDouble(br.readLine());
                if(num == 0.0){
                    System.out.println(num + " Is zero");
                }
                else if(num < 0){
                    System.out.println(num + " Is negative");
                }
                else if(num > 0){
                    System.out.println(num + " Is positive");
                }
            }
            else if(choice == 2){
                System.out.print("Enter a number = ");
                String num = br.readLine();
                if(Integer.parseInt(num) >= 0){
                    System.out.println(num.length() + " is the number of digits");
                }
                else{
                    System.out.println((num.length()-1) + " is the number of digits");
                }

                System.out.println(countDigits(Integer.parseInt(num)));
            }
            else if(choice == 3){
                System.out.print("Enter 1st number = ");
                double a = Double.parseDouble(br.readLine());
                System.out.print("Enter 2nd number = ");
                double b = Double.parseDouble(br.readLine());
                System.out.print("Enter 3rd number = ");
                double c = Double.parseDouble(br.readLine());

                if(a == b && b == c){
                    System.out.println("All are equal!");
                }
                else if(a != b && b != c && a !=c){
                    System.out.println("All are different!");
                }
                else{
                    System.out.println("Neither all are equal or different");
                }
            }
            else if(choice == 4){
                System.out.println("Exiting....");
                isRunning = false;
            }
            else{
                System.out.println("Enter a VALID choice!");
            }
        }
    }

    static int countDigits(int n){
        if(n == 0){
            return 1;
        }
        
        int digit = 0;

        while(n != 0){
            digit++;
            n = n / 10;
        }

        return digit;
    }
}