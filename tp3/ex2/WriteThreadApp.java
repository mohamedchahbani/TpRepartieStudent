import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class WriteThreadApp extends Thread{

    int portS;
    
    public WriteThreadApp(int portS){
        
        this.portS=portS;
    }
    public void run(){
        try {
            Scanner sc = new Scanner(System.in);
            while (true) {
                String message = sc.nextLine();
                byte[] buffer = message.getBytes();
                DatagramPacket dp = new DatagramPacket(buffer, buffer.length,InetAddress.getByName("localhost"),portS);
                DatagramSocket ds = new DatagramSocket();
                ds.send(dp);
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}