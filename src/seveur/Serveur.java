package seveur;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Serveur {
	private static int client = 0 ; 
    private static boolean serveur = true;
	public static void main(String[] args) {
		//lancement de sev
		try {
			ServerSocket  serv = new ServerSocket(789);
			System.out.println("Server UP. awaiting connection .......");
			while (serveur) {
				//connection reception
			Socket s = serv.accept();
			client++ ; 
			new ServiceClient(s , client).start();
				
				
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	 
	}

}
