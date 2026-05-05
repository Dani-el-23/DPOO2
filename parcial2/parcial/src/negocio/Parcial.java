package negocio;

public class Parcial {
	public int potencial(int b, int e) throws Exception {
		if (e < 0) {
			throw new Exception("exponente no puede ser negativo enteros.");}
		
		if (b == 0 & e==0) {throw new Exception("indeterminacion"); }
		
		int resultado = 1;
		for (int i = 0; i<e; i++) {
			
			if (b != 0 && resultado > 2147483647 / b) {
				throw new Exception("resultado excede limite");
				
				
			}
			
			resultado = resultado * b;
					
		}
		return resultado;
	}
}

	

