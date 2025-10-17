import java.util.Iterator;
import java.util.Scanner;
public class Ejercicio9 {

	public static void main(String[] args) {
		
		int altura;
		String car;
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("¿Cual es la altura de la piramide?");
		altura= s.nextInt();
		System.out.println("¿Con que caracter la quieres construir?");
		car=s.next();
	
		
		for (int i=1; i<=altura;i++) {
			for (int j = 1; j <= (altura - i); j++) {
			    System.out.print(" ");
			    
			}for (int k = 1; k <= (2 * i - 1); k++) {
			    System.out.print(car);
			}
			System.out.println();

			
			
			
		}
		
		
		
		
		s.close();

	}

}
