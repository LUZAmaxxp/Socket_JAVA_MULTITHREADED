package client;



import java.io.IOException;

import java.io.InputStream;

import java.io.ObjectInputStream;

import java.io.ObjectOutputStream;

import java.io.OutputStream;

import java.net.Socket;

import java.net.UnknownHostException;

import java.util.Scanner;



import entity.Voiture;



public class Client {

	private static String host = "localhost";

	private static int port = 700;



	public static void main(String[] args) {

		// Creation de client

		try {

			Socket s = new Socket(host, port);

			

			

			// Creation des objets de communications

			OutputStream os = s.getOutputStream();

			InputStream is = s.getInputStream();

						

			// Creation des objets de traitements

			ObjectOutputStream oos = new ObjectOutputStream(os);

			ObjectInputStream ois  = new ObjectInputStream(is);

						

			Scanner scan = new Scanner(System.in);

			while(true) {

				System.out.println("Saisissez votre matricule :");

				String matricule = scan.next();

				

				System.out.println("Saisissez votre carburant "+"(hybride/gazoil/essence) :");

				String carburant = scan.next();

				

				System.out.println("Saisissez votre puissancec :");

				int puissance = scan.nextInt();

				

				// Creation et envoi de l'objet voiture

				Voiture v = new Voiture(matricule,carburant,puissance);

				oos.writeObject(v);

				

				//Recuperation de la reponse  du serveur

				String rep = (String) ois.readObject();

				System.out.println(rep);

				

				System.out.println("Voulez-vous continuer? (Oui/Non)");

				if(scan.next().equalsIgnoreCase("Nom"))

					break;

			}

			

			System.out.println("Client deconnecte...");

			oos.close();

			ois.close();

			scan.close();

			s.close();

		} catch (UnknownHostException e) {

			// TODO Auto-generated catch block

			e.printStackTrace();

		} catch (IOException e) {

			// TODO Auto-generated catch block

			e.printStackTrace();

		} catch (ClassNotFoundException e) {

			// TODO Auto-generated catch block

			e.printStackTrace();

		}

		



	}



}



