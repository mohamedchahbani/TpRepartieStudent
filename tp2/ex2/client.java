
import java.io.*;
import java.net.*;
import java.util.*;
public class client {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            int choix = 8 ;
            String msg;
            while (choix != 0) {
                System.err.println("1 : service Etudiant ");
                System.err.println("2 : service Moyenne ");
                System.err.println("0 : exit");
                msg = sc.nextLine();
                choix = Integer.parseInt(msg);

                if (choix == 1) {
                    Socket s = new Socket("localhost", 2000);
                    PrintWriter pw = new PrintWriter(s.getOutputStream());
                    msg = sc.nextLine();
                    
                    
                }
            }
            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
