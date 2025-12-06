import java.io.*;
import java.net.*;

public class ServeurTCP {
    private static final int PORT = 12345;
    
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Serveur démarré sur le port " + PORT);
            System.out.println("En attente de connexion client...");
            
            // Attente de connexion client
            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connecté: " + clientSocket.getInetAddress());
            
            // Flux d'entrée/sortie
            BufferedReader in = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(
                clientSocket.getOutputStream(), true);
            
            String message;
            // Lecture des messages jusqu'à recevoir "fin"
            while ((message = in.readLine()) != null) {
                System.out.println("Client: " + message);
                
                if ("fin".equalsIgnoreCase(message.trim())) {
                    System.out.println("Fin de la conversation demandée par le client");
                    break;
                }
                
                // Réponse du serveur
                out.println("Message reçu: " + message);
            }
            
            // Fermeture des ressources
            in.close();
            out.close();
            clientSocket.close();
            System.out.println("Connexion fermée");
            
        } catch (IOException e) {
            System.err.println("Erreur serveur: " + e.getMessage());
        }
    }
}