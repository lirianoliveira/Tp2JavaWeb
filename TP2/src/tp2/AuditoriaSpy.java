package tp2;

public class AuditoriaSpy implements Auditoria {
	
	public boolean registraConsultaP = false;

	@Override
	public void registrarConsulta(String medico, String paciente) {
		// TODO Auto-generated method stub
		 registraConsultaP = true;
		
	}

}
