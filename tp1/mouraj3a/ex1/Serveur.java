import java.net.*;
import java.io.*;
import java.util.*;

public class Serveur{
	public static void main(String []args){
		try{
			ServerSocket ss = new ServerSocket (2000,5);
			System.out.println("server is online");
			while(true){
				Socket s = ss.accept();
				PrintWriter pw = new PrintWriter(s.getOutputStream());
				BufferedReader reader = new BufferedReader(new InputStreamReader(s.getInputStream()));
				
				Scanner sc =new Scanner(System.in);
				String message;
				while(true){
					message = reader.readLine();
					System.out.println("Client : "+message);
					if(message.equals("fin")){break;}
					System.out.print("Serveur : ");

					message = sc.nextLine();
					if(message.equals("fin")){
						break;
					}
					pw.println(message);
					pw.flush();
				}	
			}
		}catch(Exception e){

		}
	}

}