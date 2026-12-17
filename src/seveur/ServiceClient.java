package seveur;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import entity.Voiture;

public class ServiceClient extends Thread {

	private static final String RESET = "\u001B[0m";
	private static final String GREEN = "\u001B[32m";
	private static final String YELLOW = "\u001B[33m";
	private static final String RED = "\u001B[31m";
	private static final String CYAN = "\u001B[36m";
	private static final String BOLD = "\u001B[1m";

	private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("HH:mm:ss");

	private Socket s;
	private int num;

	public ServiceClient(Socket s, int num) {
		super();
		this.s = s;
		this.num = num;
	}

	private String heure() {
		return LocalDateTime.now().format(TS);
	}

	@Override
	public void run() {
		try {
			OutputStream os = s.getOutputStream();
			InputStream is = s.getInputStream();
			ObjectOutputStream oos = new ObjectOutputStream(os);
			ObjectInputStream ois = new ObjectInputStream(is);

			String ip = s.getRemoteSocketAddress().toString();
			System.out.println(GREEN + "  [" + heure() + "] " + BOLD + "Client #" + num + RESET + GREEN
					+ " connecte depuis " + ip + RESET);

			while (true) {
				Voiture v = (Voiture) ois.readObject();

				double taxe = calculerTaxe(v);

				String rep;
				if (taxe < 0) {
					rep = "Carburant '" + v.getCarburant() + "' inconnu - taxe non calculee";
				} else if (taxe == 0) {
					rep = "Vignette : " + v.getMatricule() + " (" + v.getCarburant() + ", " + v.getPuissance()
							+ "ch) -> EXONERE (0 DH)";
				} else {
					rep = "Vignette : " + v.getMatricule() + " (" + v.getCarburant() + ", " + v.getPuissance()
							+ "ch) -> " + (int) taxe + " DH";
				}

				oos.writeObject(rep);
				oos.flush();

				System.out.println(CYAN + "  [" + heure() + "] " + BOLD + "Client #" + num + RESET + CYAN
						+ " demande : " + v.getMatricule() + " | taxe = " + (taxe < 0 ? "?" : (int) taxe + " DH")
						+ RESET);
			}

		} catch (EOFException e) {
			System.out.println(YELLOW + "  [" + heure() + "] " + BOLD + "Client #" + num + RESET + YELLOW
					+ " deconnecte." + RESET);
		} catch (IOException e) {
			System.out.println(RED + "  [" + heure() + "] " + BOLD + "Client #" + num + RESET + RED
					+ " erreur reseau : " + e.getMessage() + RESET);
		} catch (ClassNotFoundException e) {
			System.out.println(RED +  "  [" + heure() + "] " + BOLD + "Client #" + num + RESET + RED
					+ " objet invalide recu." + RESET);
		} finally {
			try {
				s.close();
			} catch (IOException ignored) {
			}
		}
	}

	private double calculerTaxe(Voiture v) {
		String carburant = v.getCarburant();
		int puissance = v.getPuissance();

		if (carburant.equalsIgnoreCase("hybride"))
			return 0;
		else if (carburant.equalsIgnoreCase("essence")) {
			if (puissance < 8)
				return 350;
			else if (puissance <= 10)
				return 650;
			else if (puissance <= 14)
				return 3000;
			else
				return 8000;
		} else if (carburant.equalsIgnoreCase("gazoil")) {
			if (puissance < 8)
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
