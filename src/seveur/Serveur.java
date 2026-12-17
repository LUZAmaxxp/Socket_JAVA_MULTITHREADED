package seveur;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Serveur {

	private static final String RESET = "\u001B[0m";
	private static final String GREEN = "\u001B[32m";
	private static final String CYAN = "\u001B[36m";
	private static final String BOLD = "\u001B[1m";

	private static final int PORT = 700;
	private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("HH:mm:ss");

	private static int client = 0;
	private static boolean serveur = true;

	public static void main(String[] args) {
		try {
			ServerSocket serv = new ServerSocket(PORT);

			System.out.println(CYAN + BOLD + "\n  ========================================");
			System.out.println("   SERVEUR - Calcul de taxe vignette");
			System.out.println("  ========================================" + RESET);
			System.out.println(GREEN + "  [" + LocalDateTime.now().format(TS) + "] "
					+ BOLD + "Serveur demarre" + RESET + GREEN + " sur le port " + PORT + RESET);
			System.out.println(GREEN + "  [" + LocalDateTime.now().format(TS) + "] "
					+ "En attente de connexions ..." + RESET + "\n");

			while (serveur) {
				Socket s = serv.accept();
				client++;
				new ServiceClient(s, client).start();
			}
		} catch (IOException e) {
			System.out.println("\u001B[31m  [ERREUR] Impossible de demarrer sur le port " + PORT + " : "
					+ e.getMessage() + "\u001B[0m");
			e.printStackTrace();
		}
	}
}
