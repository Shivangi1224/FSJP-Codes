import java.util.*;
import java.io.*;
import java.lang.*;

class BasicCalculator{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number 1: ");
        double a = Double.parseDouble(br.readLine());
        System.out.print("Enter number 2: ");
        double b = Double.parseDouble(br.readLine());

        System.out.println("The sum of two numbers is " + (a+b));
        System.out.println("The difference of two number is " + (a-b));
        System.out.println("The product of two numbers is " + (a*b));
        System.out.println("The average of two numbers is " + ((a+b) / 2));
        System.out.println("The maximum number between two numbers is " + Math.max(a,b));
        System.out.println("The minimum of two numbers is " + Math.min(a, b ));
    }
}