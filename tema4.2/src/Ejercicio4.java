import java.util.Iterator;
import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		int i,r=0;
		Scanner s = new Scanner(System.in);
		
	
		
		
		for (i =0 ;i<=3 && r != 7843;i++) {
			System.out.println("Introduzca la contraseña");
			r=s.nextInt();
			
			
			if (r != 7843) {
				
				System.out.println("Contraseña incorrecta");
				
			}else {
				System.out.println("Contraseña correcta");
				//break;
				//i = 4; el break rompe el codigo en este caso no psa nada 
			}
			
			
		}
		s.close();
	}

}
