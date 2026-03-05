package tp2;
import java.util.ArrayList;
import java.util.List;

public class HistoricoConsultasFake implements HistoricoConsultas {

	private List<Double> consultas = new ArrayList<>();
	
	@Override
	public void CadastrarConsultas(double valor) {
		consultas.add(valor);
	}
	@Override
	public int quantidadeConsultas() {
		return consultas.size();
	}
	
	@Override 
	public boolean temConsulta(double valor) {
		return consultas.contains(valor);
	}
	
}
