import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class server {
    public static void main(String[] args) {
        try {
            DatagramSocket ds = new DatagramSocket(2000);
            while (true) {
                byte[] buffer = new byte[400];
                
                DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
                ds.receive(dp);
                String message = new String(dp.getData(), 0, dp.getLength());
                int a = Integer.parseInt(message.trim());
                if (a<0) {
                    message = "Veuillez entrer un nombre positif ! ";
                }else{
                    int b=1;
                    while (a!=0) {
                        b*=a;
                        a--;
                    }
                    message=String.valueOf(b);
                }
                buffer = message.getBytes();
                DatagramSocket ds1 = new DatagramSocket();
                DatagramPacket dp1 = new DatagramPacket(buffer, buffer.length,InetAddress.getByName("localhost"),2001);
                ds1.send(dp1);
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
