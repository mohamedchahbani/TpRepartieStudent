import java.util.*;
import java.net.*;


public class client {

    public static void main(String[] args) {
        try {
            Scanner sc =new Scanner(System.in);
            String message ;
            while (true) {
                message = sc.nextLine();
                byte[] buffer = message.getBytes();
                DatagramPacket dp = new DatagramPacket(buffer, buffer.length,InetAddress.getByName("localhost"),2000);
                
                DatagramSocket ds = new DatagramSocket();
                ds.send(dp);
                buffer = new byte[300];
                DatagramSocket ds1 = new DatagramSocket(2001);
                DatagramPacket dp1 = new DatagramPacket(buffer, 300);
                ds1.receive(dp1);
                message = new String(buffer);
                if (!message.equals("Veuillez entrer un nombre positif ! ")) {
                    System.out.println(message);
                    break;
                }
            }

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}