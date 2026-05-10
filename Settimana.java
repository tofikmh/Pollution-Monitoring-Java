package polverisottili;

public class Settimana {

	private int anno;
	private int numeroDellaSettimana;
	private double[] valoriDiPolveri;
	
	public Settimana(int anno , int numeroDellaSettimana , double[] valoriDiPolveri) {
		this.anno = anno;
		this.numeroDellaSettimana = numeroDellaSettimana;
		this.valoriDiPolveri = valoriDiPolveri;
	}

/**
 * Calcola il valore massimo rigistrato nella settimana
 * @return il valore massimo trovato
 */
	public double ilValoreMassimo() {
		double max = valoriDiPolveri[0];
		for(int i=1; i<valoriDiPolveri.length; i++) {
			if(valoriDiPolveri[i] > max) {
				max = valoriDiPolveri[i];
			}
		}
		if(max > 75) {
			System.out.println("ALLARME: il Valore Massimo e maggiore di ( 75 ug/m^3 ).");
		}
		return max;
	}
	
/**
 * Calcola il valore media della settimana
 * @return il valore media
 */
	public double ilValoreMedia() {
		double sum = 0;
		for(int i=0; i<valoriDiPolveri.length; i++) {
			sum += valoriDiPolveri[i];
		}
		double LaMedia = (sum / valoriDiPolveri.length);
		if(LaMedia > 50.00) {
			System.out.println("ALLARME: La Media SUPERA la soglia prefissata ( 50 ug/m^3 )");
		}
		return LaMedia;
	}
}

