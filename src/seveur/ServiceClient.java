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
			//calcul tax 
			double tax = calculeTax(c);
			
			}

		} catch (Exception e) {
			// TODO: handle exception
		}

		super.run();
	}

	
	private double calculerTaxe(Car c) {

		String carburant = c.getCarburant();

		int puissance = c.getPuissance();

		

		if(carburant.equalsIgnoreCase("hybride"))

			return 0;

		else if(carburant.equalsIgnoreCase("essence")) {

			if(puissance < 8)

				return 350;

			else if (puissance <= 10) 

				return 650;

			else if (puissance <= 14) 

				return 3000;

			else

				return 8000;

		}

		else if(carburant.equalsIgnoreCase("gazoil")) {

			if(puissance < 8)

				return 700;

			else if (puissance <= 10) 

				return 1500;

			else if (puissance <= 14) 

				return 6000;

			else

				return 20000;

		}

		return -1;

	}



}
