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

	private static final String HOST = "localhost";
	private static final int PORT = 700;

	private static final String RESET = "\u001B[0m";
	private static final String CYAN = "\u001B[36m";
	private static final String GREEN = "\u001B[32m";
	private static final String YELLOW = "\u001B[33m";
	private static final String RED = "\u001B[31m";
	private static final String BOLD = "\u001B[1m";

	public static void main(String[] args) {
		try {
			System.out.println(CYAN + BOLD + "\n  ========================================");
			System.out.println("   CLIENT - Calcul de taxe vignette");
			System.out.println("  ========================================" + RESET);

			System.out.println(YELLOW + "  Connexion au serveur " + HOST + ":" + PORT + " ..." + RESET);
			Socket s = new Socket(HOST, PORT);
			System.out.println(GREEN + "  [OK] Connecte au serveur !" + RESET + "\n");

			OutputStream os = s.getOutputStream();
			InputStream is = s.getInputStream();
			ObjectOutputStream oos = new ObjectOutputStream(os);
			ObjectInputStream ois = new ObjectInputStream(is);

			Scanner scan = new Scanner(System.in);

			while (true) {
				System.out.println(BOLD + "  --- Nouvelle voiture ---" + RESET);

				System.out.print(CYAN + "  Matricule          : " + RESET);
				String matricule = scan.next();
				System.out.println("  " + BOLD + matricule + RESET);

				System.out.print(CYAN + "  Carburant (hybride/gazoil/essence) : " + RESET);
				String carburant = scan.next();
				while (!carburant.equalsIgnoreCase("hybride") && !carburant.equalsIgnoreCase("gazoil")
						&& !carburant.equalsIgnoreCase("essence")) {
					System.out.print(RED + "  [ERREUR] Carburant invalide. Reessayez : " + RESET);
					carburant = scan.next();
				}
				System.out.println("  " + BOLD + carburant + RESET);

				System.out.print(CYAN + "  Puissance (ch)     : " + RESET);
				int puissance = scan.nextInt();
				System.out.println("  " + BOLD + puissance + RESET);

				Voiture v = new Voiture(carburant, matricule, puissance);
				oos.writeObject(v);
				oos.flush();

				String rep = (String) ois.readObject();
				System.out.println(GREEN + "  >> " + rep + RESET + "\n");

				System.out.print(YELLOW + "  Voulez-vous continuer ? (Oui/Non) : " + RESET);
				String suite = scan.next();
				System.out.println("  " + BOLD + suite + RESET);
				if (suite.equalsIgnoreCase("Non") || suite.equalsIgnoreCase("N")) {
					break;
				}
				System.out.println();
			}

			System.out.println(CYAN + "\n  Client deconnecte. Au revoir !" + RESET);
			oos.close();
			ois.close();
			scan.close();
			s.close();

		} catch (UnknownHostException e) {
			System.out.println(RED + "\n  [ERREUR] Serveur introuvable : " + HOST + ":" + PORT + RESET);
			e.printStackTrace();
		} catch (IOException e) {
			System.out.println(RED + "\n  [ERREUR] Problème de connexion réseau." + RESET);
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			System.out.println(RED + "\n  [ERREUR] Réponse invalide du serveur." + RESET);
			e.printStackTrace();
		}
	}
}
