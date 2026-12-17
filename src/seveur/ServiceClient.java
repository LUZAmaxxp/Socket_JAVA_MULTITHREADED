package seveur;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;

import entity.Car;

public class ServiceClient extends Thread {
	private Socket s;
	private int numero;

	public ServiceClient(Socket s, int numero) {
		super();
		this.s = s;
		this.numero = numero;
	}

	@Override
	public void run() {
		// TODO Auto-generated method
		try {
			OutputStream os =  s.getOutputStream();
			InputStream is = s.getInputStream();
			
			ObjectOutputStream oos  = new ObjectOutputStream(os);
			ObjectInputStream ois  = new ObjectInputStream(is);
			String ip  = s.getRemoteSocketAddress().toString();
			System.out.println("client ip adresse" + ip );
			while(true ) {
			Car c  = (Car) ois.readObject();
				
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		super.run();
	}

}
