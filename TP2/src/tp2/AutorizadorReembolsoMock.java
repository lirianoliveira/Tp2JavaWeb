package tp2;

public class AutorizadorReembolsoMock implements AutorizadorReembolso{
	
	private boolean ReembolsoFoiAutorizado = false;
	
	@Override
	public boolean autorizadorReembolso(String medico, String Paciente, Double valor) {
		ReembolsoFoiAutorizado = true;
		return true;
	}
	public boolean ReembolsoFoiAutorizado() {
		return ReembolsoFoiAutorizado;
	}

}
