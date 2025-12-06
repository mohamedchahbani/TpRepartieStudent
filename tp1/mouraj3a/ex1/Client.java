import java.util.*;
import java.net.*;
import java.io.*;

public class Client {
	public static void main(String [] args){
		System.out.println("client cv");
		try{
			Socket s = new Socket("localhost",2000);
			PrintWriter pw = new PrintWriter(s.getOutputStream());
			BufferedReader reader = new BufferedReader(new InputStreamReader(s.getInputStream()));
			String message;
			Scanner sc = new Scanner(System.in);
			while (true){
				System.out.print("Client : ");
				while (true) {
					message = sc.nextLine();
					if(message.equals("fin")){break;}
					pw.println(message);
					pw.flush();
					message = reader.readLine();
					if(message.equals("fin")){break;}
					System.out.println("Serveur :"+message);
				}
				
			}
			
		}catch(Exception e){
		}
	}

}