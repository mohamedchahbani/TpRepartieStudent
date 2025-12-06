import java.io.*;
import java.net.*;

public class Serveur {
    public static void main(String[] args) {
        try {
            ServerSocket ss1 =new ServerSocket(2000,5);
            ServerSocket ss2 =new ServerSocket(3000,5);
            EtudThreads etudThreads = new EtudThreads(ss1);
            MoyThread moyThread = new MoyThread(ss2);
            etudThreads.start();
            moyThread.start();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
    
}