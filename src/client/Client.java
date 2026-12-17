package client;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
  private static String host  = "localhost";
   private static int port  = 789;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Socket s = new Socket(host , port);
			OutputStream os =  s.getOutputStream();
			InputStream is = s.getInputStream();
			
			ObjectOutputStream oos  = new ObjectOutputStream(os);
			ObjectInputStream ois  = new ObjectInputStream(is);
			Scanner c = new Scanner(System.in) ; 
			
			
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
