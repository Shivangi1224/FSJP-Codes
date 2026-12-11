import java.io.*;

public class NumberGame {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        for (int i = 0; i < 3; i++) { // maximum 3 attempts 
            
            try{
                System.out.print("Enter a number between 1 - 10 = ");
                int number = Integer.parseInt(br.readLine());

                if(number >= 1 && number <= 10 && number % 2 == 0){
                    System.out.println("EXCELLENT!");
                    break;
                }
                else if(i == 2){
                    System.out.println("No more attempts! The correct answer should be an even number.");
                }
                else{
                    System.out.println("TRY AGAIN!");
                }
            }
            catch(NumberFormatException e){
                System.out.println("ENTER A VALID INTEGER VALUE!, try again");
                i--;
            }
        }
    }
}