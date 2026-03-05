package tp2;

public class CalculadoraReembolso {
	public double Cobertura(double valor, double percentualCober) 
	{
		return valor*(percentualCober/100);
	}
	
	public double coberturaPaciente(double valor, double percentualCober, Paciente paciente) 
	{
		return valor*(percentualCober/100);
	}

	public double calculadoraPercentual(int valor, PlanoSaude plano) 
	{
		return valor*(plano.getpercentualCobertura()/100);
	}


	private AutorizadorReembolso autorizar;
	public CalculadoraReembolso() {}
	public CalculadoraReembolso(AutorizadorReembolso autorizar) {
		this.autorizar = autorizar;
	}
	public double calcularReembolsoAutorizado(String medico, String paciente, double valor, double percentual) {
		
		boolean autorizarR = autorizar.autorizadorReembolso(medico, paciente, valor);
		
		if (!autorizarR) {
			throw new RuntimeException("Reembolso não autorizado");
		}
		return valor * (percentual/100);
	}
	
	public double CoberturaMax(double valor, double percentualCober) 
	{
		double cobertura = valor * (percentualCober/100);
		if(cobertura > 150) {
			return 150;
		}
		return cobertura;
	}
	
}


