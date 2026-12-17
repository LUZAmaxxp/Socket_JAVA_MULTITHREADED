package seveur;

import java.net.Socket;

public class ServiceClient extends Thread {
	private Socket s ;
	private int  numero ;
	public ServiceClient(Socket s, int numero) {
		super();
		this.s = s;
		this.numero = numero;
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		super.run();
	}

}
