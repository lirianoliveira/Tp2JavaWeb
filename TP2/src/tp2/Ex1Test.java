package tp2;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;



class Ex1Test {
	
 @Test
 public void ReembolsoDeveSer140 () {
		
		Ex1 calcularCober = new Ex1 ();
		double resultado = calcularCober.Cobertura(200, 70);
		assertEquals(140.0, resultado, 0.001);
		
	}
 
 @Test
 public void ValorZeroCoberturaZero() {
		
		Ex1 calcularCober = new Ex1 ();
		double resultado = calcularCober.Cobertura(0, 70);
		assertEquals(0, resultado, 0.001);
		
	}

@Test
public void CoberturaTotal() {
	
	Ex1 calcularCober = new Ex1 ();
	double resultado = calcularCober.Cobertura(100, 100);
	assertEquals(100, resultado, 0.001);
	
}

@Test
public void PercentualZeroSemCobertura() {
	
	Ex1 calcularCober = new Ex1 ();
	double resultado = calcularCober.Cobertura(100, 0);
	assertEquals(0, resultado, 0.001);
	
}
}
