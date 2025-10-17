import java.util.Scanner;
public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int cont=0,suma=0;
		double n =0,media;
		Scanner s = new Scanner(System.in);
		
	do {
			
		System.out.println("Escribe un numero");
		n = s.nextDouble();
		if (n>0) {
			suma+=n;
			cont++;
		}else {
			suma+=0;
			cont+=0;
		}
		
		
			
	} while (n>0);
	media=suma/cont;
	System.out.println(media);
		
	}

}
