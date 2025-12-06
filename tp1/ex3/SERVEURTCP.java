import java.io.*;
import java.net.*;

public class SERVEURTCP {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(2000);
            System.out.println("Serveur connecte sur le port 2000");
            while (true) {
                Socket socket = ss.accept();
                ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

                Voiture v1 = (Voiture) ois.readObject();
                System.err.println("Client : voiture envoyé");
                v1.prixVente = (float)(v1.prixAchat-v1.km*0.15);
                System.err.println("Serveur : encours de calculé la prixVente");
                ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
                System.err.println("Serveur : voiture envoyé");
                oos.writeObject(v1);
                oos.flush();
                socket.close();
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
