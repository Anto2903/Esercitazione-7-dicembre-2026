package dic07;

import java.util.*; //importo tutto il package util di java che comprende sia Scanner che ArrayList

public class ListaNomi {
	public ArrayList<String> lista = new ArrayList<>(); // mi setto l'arraylist
	public Scanner input = new Scanner(System.in); //apro lo scanner
	public String nomi = "";
	
	public void inserisciNomi() { 
		System.out.println("Inserisci qui i nomi dei tuoi familiari (scrivi stop quando hai finito)");
		
		while (true) { 
			String nomi = input.nextLine();
			
			if (nomi.equalsIgnoreCase("stop")) { // se nomi è uguale a stop il ciclo deve interrompersi
					System.out.println("--Sei arrivata/o alla fine della lista--");
					break; // interrompe il ciclo 
					
				} else {
					lista.add(nomi);
				}
		} // fine while
		System.out.println(); // riga vuota per lo spazio
	}
	
	public void stampaNomi() {
		System.out.println("--Lista dei nomi inseriti--");
		
		for (String nomi : lista) {	
				System.out.println(nomi);	
		} //fine ciclo for
		
		System.out.println(); // riga vuota per lo spazio
		
		input.close(); // termino scanner
		System.exit(0); // chiudo l'intero programma
	}
}
