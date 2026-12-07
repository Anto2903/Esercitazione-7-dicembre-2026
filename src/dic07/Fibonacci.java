package dic07;

public class Fibonacci {
	public int limite = 100; // voglio stampare valori non oltre il 100
	public int a = 0, b = 1;
	public int n;
	
	public void mostraSequenza() {
	   while (a <= limite) {
		   System.out.print(a + " ");
			n = a + b;
			a = b;
			b = n;
	   }
	}
}
