import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            IntCentInch ici = (IntCentInch) Naming.lookup("Cent-Inch");
            Scanner sc = new Scanner(System.in);
            double a = sc.nextDouble();
            System.out.println("Cent = "+a+" Inch = "+ici.centToInch(a));
            System.out.println("Inch = "+a+" Cent = "+ici.inchToCent(a));

            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}