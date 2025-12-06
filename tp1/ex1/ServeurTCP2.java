import java.io.*; //entee sortie
import java.net.*;//
import java.util.Scanner;
public class ServeurTCP2 {
    public static void main(String[]args){
        
        try {
            System.out.println("Serveur est connecté sur le port 2020");
            ServerSocket ss = new ServerSocket(2020);
           
            while (true) {
                Socket socket = ss.accept();
                System.out.println("le client est Connecté ");

                  while (true) {
                     InputStream in = socket.getInputStream();
                InputStreamReader reader = new InputStreamReader(in);
                BufferedReader br = new BufferedReader(reader);
                String msg = br.readLine();
                   System.out.println("Client :" +msg);
                if (msg.equals("fin")) {
                        socket.close();
                        System.out.println("Session Términer");
                        break;
                    }
                
             
                  Scanner sc = new Scanner(System.in);
                    System.out.print("Serveur : ");
                    String rep = sc.nextLine();
                    OutputStream out = socket.getOutputStream();
                    PrintWriter ptw = new PrintWriter(out);
                    ptw.println(rep);
                    ptw.flush();                    
                }
                
            }
            
        } catch (Exception e) {
        }    
    }
}
