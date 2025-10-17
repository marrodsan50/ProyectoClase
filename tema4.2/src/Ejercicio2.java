import java.util.Iterator;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		int n=320;
		
		for (int i = 320; i>=160;i-=20) {
			System.out.println(i);
			
			
		}while (n>=160) {
			System.out.println(n);
			n-=20;
			
		}do {
			System.out.println(n);
			n-=20;
		} while (n>=160);
	

	}

}
