package ex2;

import java.io.*;
import java.net.*;
import java.util.Scanner;

class ClientTCP {

    public static void main(String[] args) {
        try {
                Socket socket = new Socket("localhost",2020);
                System.out.println("Client Connecté ");
                OutputStream out = socket.getOutputStream();
                PrintWriter pw= new PrintWriter(out);
                Scanner sc = new Scanner(System.in);
                String msg;                
                msg = sc.nextLine();
                pw.println(msg);
                pw.flush();
                System.out.println("Vous :" +msg);
                
                out = socket.getOutputStream();
                pw= new PrintWriter(out);
                msg = sc.nextLine();
                pw.println(msg);
                pw.flush();
                System.out.println("Vous :" +msg);
                InputStreamReader reader = new InputStreamReader(socket.getInputStream());
                BufferedReader br = new BufferedReader(reader);
                String msg1;
                msg1 = br.readLine();
                System.out.println("serveur : "+msg1);
                socket.close();
                System.out.println("Session Terminé");

            
        }

         catch (Exception e) {
            // TODO: handle exception
        }
    }
}
    
