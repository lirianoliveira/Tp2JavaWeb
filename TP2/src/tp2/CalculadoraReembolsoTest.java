package tp2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.*;


class CalculadoraReembolsoTest {

	
 @Test
 public void ReembolsoDeveSer140 () {
		
	 CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
		double resultado = calcularCober.Cobertura(200, 70);
		assertEquals(140.0, resultado, 0.001);
		
	}
 
 @Test
 public void ValorZeroCoberturaZero() {
		
		CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
		double resultado = calcularCober.Cobertura(0, 70);
		assertEquals(0, resultado, 0.001);
		
	}

@Test
public void CoberturaTotal() {
	
	CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
	double resultado = calcularCober.Cobertura(100, 100);
	assertEquals(100, resultado, 0.001);
	
}

@Test
public void PercentualZeroSemCobertura() {
	
	CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
	double resultado = calcularCober.Cobertura(100, 0);
	assertEquals(0, resultado, 0.001);
	
}


@Test
public void ReembolsoDeveSer140ComPacienteDummy () {
	CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
	Paciente paciente = new Paciente(null, 0);
	double resultado = calcularCober.coberturaPaciente(200, 70, paciente);
	assertEquals(140.0, resultado, 0.001);
	
}


private HistoricoConsultasFake historico ;

@BeforeEach 

void setup() {
	historico = new HistoricoConsultasFake();
	
}

@Test
void CadastrarUmaConsulta() {
	historico.CadastrarConsultas(200.0);
	
	assertEquals(1, historico.quantidadeConsultas());
}

@Test
void VerificarConsultaExiste() {
	historico.CadastrarConsultas(200.0);
	
	assertTrue(historico.temConsulta(200.0));
}


@Test
public void CalcularCobertura50Porc () {
	PlanoSaude planoStub = new PlanoSaude() {
		@Override 
		public double getpercentualCobertura() {
			return 50;
		}
	};
	CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
	
	double resultado = calcularCober.calculadoraPercentual(200, planoStub);
	assertEquals(100.0, resultado, 0.001);
	
}

@Test
public void CalcularCobertur80Porc () {
	PlanoSaude planoStub = new PlanoSaude() {
		@Override 
		public double getpercentualCobertura() {
			return 80;
		}
	};
	CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
	
	double resultado = calcularCober.calculadoraPercentual(200, planoStub);
	assertEquals(160.0, resultado, 0.001);
	
}



@Test
public void ChamarAuditoriaAoRegistrarNovaConsulta () {
	
	AuditoriaSpy auditoriaSpy = new AuditoriaSpy();
	SistemaConsultas sistema = new  SistemaConsultas(auditoriaSpy);
	
	sistema.registrarConsulta("Paola", "Lola");
	assertTrue(auditoriaSpy.registraConsultaP);
	
	
}

@Test 
public void autorizarReembolso() {
	
	AutorizadorReembolso mockAutorizador = mock(AutorizadorReembolso.class);
	
	when(mockAutorizador.autorizadorReembolso("Paola", "Lola", 200.0)).thenReturn(true);
	CalculadoraReembolso calcular = new CalculadoraReembolso(mockAutorizador);
	double resultadoReembolso = calcular.calcularReembolsoAutorizado("Paola", "Lola", 200.0, 50);
	assertEquals(100.0, resultadoReembolso, 0.001);
	
}


private Paciente padraConsultaPaciente () {
	return new Paciente ("Paola", 30);
	
	}

@Test 
public void testeCoberturaPacientePadrao() {
	CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
	Paciente novoPaciente =  padraConsultaPaciente ();
	double result = calcularCober.coberturaPaciente(200, 80, novoPaciente);
	assertEquals (160.0, result, 0.001);
}

private void assertDouble (double valorEsperado, double valorReal) {
	
	assertEquals(valorEsperado, valorReal, 0.01);
}
@Test
public void ReembolsoDeveSer140C () {
		
	 CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
		double resultado = calcularCober.Cobertura(200, 70);
		assertDouble(140.0, resultado);
		
	}

@Test
public void CalcularCobertur80PorcN () {
	PlanoSaude planoStub = new PlanoSaude() {
		@Override 
		public double getpercentualCobertura() {
			return 80;
		}
	};
	CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
	
	double resultado = calcularCober.calculadoraPercentual(200, planoStub);
	assertDouble(160.0, resultado);
	
}

@Test
public void testarLimiteMaxReebolso () {
	CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
	double result = calcularCober.Cobertura(170, 100);
	assertDouble(170, result);
}
@Test
public void TesteReembolsoStubMockHelper() {
	CalculadoraReembolso calcularCober = new CalculadoraReembolso ();
	Paciente paciente = padraConsultaPaciente();
	PlanoSaude plano = new PlanoSaudeStub();
	AutorizadorReembolsoMock autorizador = new AutorizadorReembolsoMock();
	double valorCon = 250;
	double percentual = plano.getpercentualCobertura();
	double reembolso = calcularCober.Cobertura(valorCon, percentual);
	boolean autorizado = autorizador.autorizadorReembolso("Paola", "João", reembolso);
	
	assertTrue(autorizador.ReembolsoFoiAutorizado());
	
	assertTrue(autorizado);
	
	assertDouble(125.0, reembolso);
	
	
}


}


