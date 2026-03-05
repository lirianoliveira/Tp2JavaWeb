package tp2;

public class SistemaConsultas {
	
	private Auditoria auditoria;
	
	public SistemaConsultas (Auditoria auditoria) {
		
		this.auditoria = auditoria;
		
	}
	public void registrarConsulta(String medico, String paciente) {
		
		auditoria.registrarConsulta(medico, paciente);
	}

}
