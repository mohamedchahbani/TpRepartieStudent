import java.io.*;
import java.net.*;

public class Serveur {

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(2000,5);
            System.out.println("Serveur connecté sur le port 2000");
            while (true) {
                Socket s = ss.accept();
                System.out.println("un client est connecté sur le serveur");
                ConnectionThread ct = new ConnectionThread(s);
                ct.start();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}

