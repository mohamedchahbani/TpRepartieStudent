import java.io.*;
import java.net.*;
import java.util.*;

public class client {
    public static void main(String[] args) {
        try {
            Socket s= new Socket("localhost", 2000);

            PrintWriter pw = new PrintWriter(s.getOutputStream());
            BufferedReader reader = new BufferedReader(new InputStreamReader(s.getInputStream()));

            Scanner sc = new Scanner(System.in);
            String message;
            System.out.print("a = ");
            message = sc.nextLine();
            System.out.println();
            pw.println(message);
            System.out.print("operateur = ");
            message = sc.nextLine();
            System.out.println();
            pw.println(message);
            System.out.print("b = ");
            message = sc.nextLine();
            System.out.println();
            pw.println(message);
            pw.flush();
            message = reader.readLine();
            System.out.println("Resultat = "+message);
            s.close();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
