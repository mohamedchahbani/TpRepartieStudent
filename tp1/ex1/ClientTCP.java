import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientTCP {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int PORT = 12345;
    
    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_ADDRESS, PORT);
             BufferedReader in = new BufferedReader(
                 new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(
                 socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {
            
            System.out.println("Connecté au serveur " + SERVER_ADDRESS + ":" + PORT);
            System.out.println("Tapez vos messages (tapez 'fin' pour terminer):");
            
            String message;
            // Lecture des messages au clavier
            while (true) {
                System.out.print("Vous: ");
                message = scanner.nextLine();
                
                // Envoi du message au serveur
                out.println(message);
                
                if ("fin".equalsIgnoreCase(message.trim())) {
                    System.out.println("Fin de la conversation");
                    break;
                }
                
                // Réception de la réponse du serveur
                String response = in.readLine();
                if (response != null) {
                    System.out.println("Serveur: " + response);
                }
            }
            
        } catch (UnknownHostException e) {
            System.err.println("Serveur introuvable: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erreur client: " + e.getMessage());
        }
    }
}