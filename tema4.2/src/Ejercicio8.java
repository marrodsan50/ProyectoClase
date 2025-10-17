import java.util.Iterator;

public class Ejercicio8 {

	public static void main(String[] args) {
		int anio;
		for (int i =2000 ;i<=2100 ;i++) {
			anio=i;
			if (anio%4==0 && anio%100!=0 ) {
				System.out.println(anio);
				
				
			}else if (anio%400==0) {
				System.out.println(anio);
			} else {
				

			}
			
			
		}

	}

}
