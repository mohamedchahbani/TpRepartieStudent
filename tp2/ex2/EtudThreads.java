import java.io.*;
import java.net.*;

public class EtudThreads extends Thread {
    ServerSocket ss;
    public EtudThreads(ServerSocket ss){
        this.ss=ss;
    }
    @Override
    public void run(){
        try {
            System.err.println("Etud Service is started on port 2000");
            while (true) {
                Socket s = ss.accept();
                BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));

                ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());

                String prenom;
                String nom;
                int note1;
                int note2;
                String message;

                prenom = br.readLine();
                nom = br.readLine();
                message =br.readLine();
                note1 = Integer.parseInt(message);
                message =br.readLine();
                note2 = Integer.parseInt(message);

                Etudiant e = new Etudiant(nom, prenom, note1, note2);

                oos.writeObject(e);
                oos.flush();
            }

        } catch (Exception e) {
            // TODO: handle exception
        }

    }
}
