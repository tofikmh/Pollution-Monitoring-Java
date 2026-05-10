package polverisottili;

public class Main {

	public static void main(String[] args) {
		Input inputProcessor = new Input();
		int anno = inputProcessor.sceglireAnno();
		int laSettimana = inputProcessor.laSettimana();
		double[] valori = inputProcessor.leggiValoriPolveri();
		
		Settimana settimana = new Settimana(anno , laSettimana , valori);
		double ilValoreMassimo = settimana.ilValoreMassimo();
		double ilValoreMedia = settimana.ilValoreMedia();
		System.out.println("\n --- i risultati --- ");
		System.out.println("\nilValoreMassimo della Settimana e: " + "[" + ilValoreMassimo + "]" + 
		"\nilValoreMedia e: " +"[" + ilValoreMedia + "]");
	}

}
