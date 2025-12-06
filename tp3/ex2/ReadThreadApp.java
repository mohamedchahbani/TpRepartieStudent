import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ReadThreadApp extends Thread{

    int portS;
    
    public ReadThreadApp(int portS){
        
        this.portS=portS;
    }
    public void run(){
        try {
            
            while (true) {
                byte[] buffer = new byte[200];
                String message ;
                DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
                DatagramSocket ds = new DatagramSocket(portS);
                ds.receive(dp);
                message = new String(dp.getData(), 0, dp.getLength());
                System.out.println(message);
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}