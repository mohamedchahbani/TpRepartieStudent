import java.util.*;
import java.net.*;

public class Client1 { // Nom de classe en majuscule selon les conventions Java

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            String message;
            
            // Boucle pour lire l'entrée jusqu'à ce qu'elle ait exactement 2 caractères
            do {
                System.out.print("Entrez un message de 2 caractères: ");
                message = sc.nextLine();
            } while (message.length() != 2);
            
            // Conversion correcte en byte[] (pas Byte[])
            byte[] buffer = message.getBytes();
            
            // Création du DatagramPacket avec les bons paramètres
            DatagramPacket dp = new DatagramPacket(
                buffer, 
                buffer.length, // Utiliser buffer.length au lieu de message.length()
                InetAddress.getByName("localhost"), 
                2000
            );
            
            DatagramSocket ds = new DatagramSocket();
            ds.send(dp);
            System.out.println("Message envoyé: " + message);
            
            // Préparer la réception
            byte[] receiveBuffer = new byte[300]; // byte[] au lieu de Byte[]
            DatagramPacket dp1 = new DatagramPacket(receiveBuffer, receiveBuffer.length);
            
            // Réutiliser le même socket ou créer un nouveau sur un port différent
            DatagramSocket ds1 = new DatagramSocket(2001);
            ds1.receive(dp1);
            
            // Conversion correcte des données reçues
            String receivedMessage = new String(
                dp1.getData(), 
                0, 
                dp1.getLength() // Utiliser la longueur réelle des données
            );
            
            System.out.println("Message reçu: " + receivedMessage);
            
            // Fermer les sockets
            ds.close();
            ds1.close();
            sc.close();
            
        } catch (Exception e) {
            e.printStackTrace(); // Toujours afficher les exceptions
        }
    }
}