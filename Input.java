package polverisottili;

import java.util.Scanner;

public class Input {

	private Scanner input = new Scanner(System.in);
	
/**
 * Prende numero del anno dall'utente
 * @return il numero del anno
 */
	public int sceglireAnno() {
		Scanner input = new Scanner(System.in);
		System.out.println("Inserisci il Anno:");
		int anno = input.nextInt();
		return anno;
	}
	
/**
 * Prende il numero della settimana 
 * @return la settimana
 */
	public int laSettimana() {
		Scanner input = new Scanner(System.in);
		System.out.println("Inserisci LaSettimana:");
		int laSettimana = input.nextInt();
		return laSettimana;
	}

/**
 * legge tutti i valori di polveri sottili per tutta la settimana
 * @return i dati di polveri della settimana
 */
	public double[] leggiValoriPolveri() {
		Scanner input = new Scanner(System.in);
		double[] dati = new double[7];
		
		System.out.println("Inserisci i valori di polveri sottili per la settimana:");
		
		for(int i=0; i<dati.length; i++) {
			System.out.println("Giorno " + (i+1) + ":" );
			dati[i] = input.nextDouble();
		}
		return dati;
	}
}
