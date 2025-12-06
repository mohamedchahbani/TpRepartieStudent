import java.io.*;
import java.util.Scanner;
import java.net.*;

public class ClientTCP2j {

    public static void main(String []args){
        try {
            System.out.println("Client Connecté ");
            Socket socket = new Socket("localhost" , 2020);
            System.out.println("Client Connecté 2");
            Scanner sc = new Scanner(System.in);
            
            while (true) {
                String msg;
                OutputStream out = socket.getOutputStream();
                PrintWriter pw = new PrintWriter(out);
                msg = sc.nextLine();
                pw.println(msg);
                pw.flush();
                System.out.println("Vous :" +msg);
                InputStream in = socket.getInputStream();
                InputStreamReader read = new InputStreamReader(in);
                BufferedReader br = new BufferedReader(read);
                msg = br.readLine();
                System.out.println("Serveur : " +msg);
                if (msg.equals("fin")) {
                    socket.close();
                    break;
                    
                }
                
            }


        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}