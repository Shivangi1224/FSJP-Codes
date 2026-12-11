import java.io.*;

class Telephone{
    String name;
    String phoneno;
    int pincode;

    Telephone(String name, String phoneno, int pincode){
        this.name = name;
        this.phoneno = phoneno;
        this.pincode = pincode;
    }

    void showTel(Telephone t){
        System.out.println(t.name + "\t" + t.phoneno + "\t" + t.pincode);
    }
}

public class TelephoneCode {
    public static void main (String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter number of records = ");
        int n = Integer.parseInt(br.readLine());

        Telephone[] list = new Telephone[n];

         for (int i = 0; i < n; i++) {
            System.out.println("Enter details of person " + (i + 1));
            System.out.print("Name: ");
            String name = br.readLine();
            System.out.print("Phone no: ");
            String phone = br.readLine();
            System.out.print("Pincode: ");
            int pin = Integer.parseInt(br.readLine());

            list[i] = new Telephone(name, phone, pin);
        }

        // bubble sort for sorting pincode
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list[j].pincode > list[j + 1].pincode) {
                    Telephone temp = list[j];
                    list[j] = list[j + 1];
                    list[j + 1] = temp;
                }
            }
        }

        for(int i = 0; i < n; i++){
            list[i].showTel(list[i]);
        }
    }
}