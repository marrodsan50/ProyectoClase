import java.util.Iterator;
import java.util.Scanner;


public class Ejercicio7 {

	public static void main(String[] args) {
		
		
		int n,nuevo,cuadrado,cubo;
		Scanner s = new Scanner(System.in);
		
		
		System.out.println("Escribe un numero");
		n=s.nextInt();
		
		System.out.printf("%-15s %-15s %-15s%n","Número","Cuadrado","Cubo");
		for (int i = 0;i<=5 ;i++) {
			nuevo=n+i;
			cuadrado=n*n;
			cubo=n*n*n;
			System.out.printf("%-15s %-15s %-15s%n",nuevo,cuadrado,cubo);
			
		}
		
		s.close();

	}

}
