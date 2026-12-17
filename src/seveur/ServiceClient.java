package seveur;



import java.io.EOFException;

import java.io.IOException;

import java.io.InputStream;

import java.io.ObjectInputStream;

import java.io.ObjectOutputStream;

import java.io.OutputStream;

import java.net.Socket;

import java.util.stream.Stream;



import entity.Voiture;



public class ServiceClient extends Thread {



	private Socket s;

	private int num;

	

	public ServiceClient(Socket s, int num) {

		super();

		this.s = s;

		this.num = num;

	}

	

	@Override

	public void run() {

		try {

			// Creation des objets de communications

			OutputStream os = s.getOutputStream();

			InputStream is = s.getInputStream();

			

			// Creation des objets de traitements

			ObjectOutputStream oos = new ObjectOutputStream(os);

			ObjectInputStream ois  = new ObjectInputStream(is);

			

			// recuperer l'adresse ip du client

			String ip = s.getRemoteSocketAddress().toString();

			System.out.println("Connexion du client numero "+ num +", Ip :"+ ip);

			

			while(true) {

				// Reception de l'opbjet voiture client

				Voiture v = (Voiture) ois.readObject();

				

				// Calcul de la taxe

				double taxe = calculerTaxe(v);

				

				// Envoyer la reponse

				String rep = "Voiture matricule "+v.getMatricule()+"de client numero "+ num +"a pour taxe : "+ taxe ;

				oos.writeObject(rep);

				

			}

		} 

		catch (EOFException e) {

			System.out.println("Le client numero" + num +" est deconnecte ...");

		}

		catch (IOException e) {

			// TODO Auto-generated catch block

			e.printStackTrace();

		} catch (ClassNotFoundException e) {

			// TODO Auto-generated catch block

			e.printStackTrace();

		}

	}



	private double calculerTaxe(Voiture v) {

		String carburant = v.getCarburant();

		int puissance = v.getPuissance();

		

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