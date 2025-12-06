import java.io.*;
import java.net.*;

public class ConnectionThread extends Thread {
    Socket s;
    public ConnectionThread (Socket s){
        this.s=s;
    }

    @Override

    public void run(){
        try {
            PrintWriter pw = new PrintWriter(s.getOutputStream());
            BufferedReader reader = new BufferedReader(new InputStreamReader(s.getInputStream()));
            String message ;
            String message2 ;
            String message3 ;
            
            message = reader.readLine();
            message2 = reader.readLine();
            message3 = reader.readLine();

            System.err.println("client : "+ message);
            System.err.println("client : "+ message2);
            System.err.println("client : "+ message3);
            int a ,b,c;
            a= Integer.parseInt(message);
            b= Integer.parseInt(message3);

            if (message2.equals("+")) {
                c=a+b;

            }else{
                if (message2.equals("-")) {
                    c=a-b;
                }else{
                    if (message2.equals("*")) {
                        c=a*b;
                    }else{
                        c=a/b;
                    }
                }
            }
            pw.println(c);
            pw.flush();
            s.close();
            System.out.println("Fin de client");
        } catch (Exception e) {
            // TODO: handle exception
        }
        

    }
}