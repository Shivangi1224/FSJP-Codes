import java.io.*;

public class OverloadedCalculator {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("--------------MENU---------------");
        System.out.println("1. Integer values");
        System.out.println("2. Float values");

        System.out.print("Enter your choice = ");
        int choice = Integer.parseInt(br.readLine());

        if(choice == 1){
            System.out.print("Enter 1st value = ");
            int a = Integer.parseInt(br.readLine());
            System.out.print("Enter 2nd value = ");
            int b = Integer.parseInt(br.readLine());

            System.out.println("--------OPERATION---------");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.print("Enter your choice = ");
            choice = Integer.parseInt(br.readLine());

            if(choice == 1){
                int res = add(a, b);
                System.out.println("Sum is " + res);
            }
            else if(choice == 2){
                int res = sub(a, b);
                System.out.println("Subtract is " + res);
            }
            else if(choice == 3){
                int res = multiply(a, b);
                System.out.println("Multiplication is " + res);
            }
            else if(choice == 4){
                int res = divison(a, b);
                System.out.println("Divison is " + res);
            }
            else{
                System.out.println("ENTER A VALID OPERATION!");
            }
        }
        else if(choice == 2){
            System.out.print("Enter 1st value = ");
            double a = Double.parseDouble(br.readLine());
            System.out.print("Enter 2nd value = ");
            double b = Double.parseDouble(br.readLine());

            System.out.println("--------OPERATION---------");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.print("Enter your choice = ");
            choice = Integer.parseInt(br.readLine());

            if(choice == 1){
                double res = add(a, b);
                System.out.println("Sum is " + res);
            }
            else if(choice == 2){
                double res = sub(a, b);
                System.out.println("Subtract is " + res);
            }
            else if(choice == 3){
                double res = multiply(a, b);
                System.out.println("Multiplication is " + res);
            }
            else if(choice == 4){
                double res = divison(a, b);
                System.out.println("Divison is " + res);
            }
            else{
                System.out.println("ENTER A VALID OPERATION!");
            }
        }
        else{
            System.out.println("SELECT A VALID OPTION!");
        }
        
    }

    static int add(int a, int b){
        return a+b;
    }
    static double add(double a, double b){
        return a+b;
    }

    static int sub(int a, int b){
        return a-b;
    }
    static double sub(double a, double b){
        return a-b;
    }

    static int multiply(int a, int b){
        return a*b;
    }
    static double multiply(double a, double b){
        return a*b;
    }

    static int divison(int a, int b){
        return a/b;
    }
    static double divison(double z, double b){
        return z/b;
    }
}