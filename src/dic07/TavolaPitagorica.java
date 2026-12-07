package dic07;

public class TavolaPitagorica {

	public static void main(String[] args) {
		int dimensione = 10;
		
		// setto le righe, ciclo for annidato
		for (int i = 1; i <= dimensione; i++) {
			
			// colonne
			for (int j = 1; j <= dimensione; j++) {
				System.out.printf("%4d", i*j);
			}
			System.out.println(); 
		}
	}

}
