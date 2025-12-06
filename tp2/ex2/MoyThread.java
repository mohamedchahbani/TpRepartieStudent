import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class MoyThread extends Thread {

    ServerSocket ss;
    public MoyThread(ServerSocket ss){
        this.ss = ss;
    }

    @Override
    public void run(){
        try {
            System.err.println("Moyenne Service is started on port 3000");
            while (true) {
                Socket s = ss.accept();
                ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
                PrintWriter pw = new PrintWriter(s.getOutputStream());
                Etudiant e = (Etudiant)ois.readObject();
                double total = (e.note1 + e.note2)*1.0;
                total= total/2;
                String message = String.valueOf(total);
                pw.println(message);
                pw.flush();
            }
            

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}