import java.io.*;
import java.net.*;
import java.util.Scanner;

public class CLIENTTCP {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 2000);
            Scanner sc= new Scanner(System.in);
            System.out.print("Client : marque : ");
            System.out.println();
            String marque = sc.nextLine();
            System.out.print("Client : prixAchat : ");
            System.out.println();
            float prixAchat = Float.parseFloat(sc.nextLine());
            System.out.print("Client : km : ");
            System.out.println();
            int km = Integer.parseInt(sc.nextLine());
            Voiture v1 = new Voiture(marque, prixAchat, km);
            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            oos.writeObject(v1);
            oos.flush();
            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            Object o1 = ois.readObject();
            v1 =(Voiture)o1;
            System.out.print("Serveur : voiture : "+v1);
            socket.close();



        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
