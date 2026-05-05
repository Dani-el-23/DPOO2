package presentacion;
import java.util.Scanner;
import negocio.Parcial;


public class Consola {
	
	public void iniciar() {
		Scanner sc = new Scanner(System.in);
		Parcial parcial = new Parcial();
		
		try {
			System.out.print("ingrese una base:");
			int b = sc.nextInt();
			
			System.out.print("ingrese un exponente:");
			int e = sc.nextInt();
			
			int resultado = parcial.potencial(b,e);
			
			System.out.print("Resultado:" + resultado);
			
		} catch (Exception e) {
			
			System.out.print("Error: " + e.getMessage());
		} finally {
			sc.close();
		}
			
			
			
		}
	}


