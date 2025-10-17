import java.util.Iterator;
import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		int r,p=0,n=0;
		
		for (int i = 0;i<10;i++) {
			System.out.println("Escribe un numero");
			r=s.nextInt();
			
			
		if (r<0) {
				
				n++;
			} else if (r>0) {
				
				p++;
			} else{
				System.out.println("El nuemero escrito no es un entero ");

			}
			
		

	}
		s.close();
		System.out.println("El numero de positivos es  "+p);
		System.out.println("El numero de negativos es  "+n);
		
}}
