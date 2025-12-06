package ex2;

import java.util.Scanner;
import java.io.*;
import java.net.*;

public class ServerTCP {

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(2020);
            System.out.println("Serveur connecté sur le port 2020");
            while (true) {
                Socket socket = ss.accept();
                System.out.println("Client Connecté");
                while (true) {
                    InputStream in =  socket.getInputStream();
                    InputStreamReader reader= new InputStreamReader(in);
                    BufferedReader br = new BufferedReader(reader);
                    String msg1;
                    msg1 = br.readLine();
                    System.out.println("client : "+msg1);

                    in= socket.getInputStream();
                    reader = new InputStreamReader(in);
                    br = new BufferedReader(reader);
                    String msg2;
                    msg2 = br.readLine();
                    System.out.println("client : "+msg2);

                    OutputStream out = socket.getOutputStream();
                    PrintWriter pw = new PrintWriter(out);
                    int a = Integer.parseInt(msg2);
                    int b = Integer.parseInt(msg1);
                    int c = a+b;
                    String msg3=msg2+"+"+msg1+"="+c;
                    System.out.println("Serveur : "+msg3);
                    pw.println(msg3);
                    pw.flush();
                    System.out.println("Server : Session Términer");
                    socket.close();
                    break;

                }
            }

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}