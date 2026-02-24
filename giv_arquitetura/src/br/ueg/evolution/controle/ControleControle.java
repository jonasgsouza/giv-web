package br.ueg.evolution.controle;

import br.ueg.evolution.controle.generico.Controle;
import br.ueg.evolution.dao.ControleDAO;
import br.ueg.evolution.modelo.Visita;
import br.ueg.evolution.utils.Retorno;

public class ControleControle extends Controle<br.ueg.evolution.modelo.Controle, ControleDAO> {

	@Override
	protected Retorno<br.ueg.evolution.modelo.Controle> verificarIntegridadeRelacional(
			br.ueg.evolution.modelo.Controle modelo) {
		// TODO Auto-generated method stub
		return new Retorno<>(true);
	}

	public Retorno<Visita> pesquisarVisita(Visita modelo) {
		
		return dao.pesquisarVisita(modelo);
	}
	
	@Override
	public Retorno<br.ueg.evolution.modelo.Controle> alterar(br.ueg.evolution.modelo.Controle modelo) {
		Retorno<br.ueg.evolution.modelo.Controle> retorno = super.alterar(modelo);
		if(retorno.isOk()) {
			retorno.setMensagem("Saída registrada.");	
		}
		return retorno;
	}
	
	@Override
	public Retorno<br.ueg.evolution.modelo.Controle> inserir(br.ueg.evolution.modelo.Controle modelo) {
		Retorno<br.ueg.evolution.modelo.Controle> retorno = super.inserir(modelo);
		if(retorno.isOk()) {
			if(modelo.getMotivo() != null) {
				retorno.setMensagem("Entrada não autorizada.");	
			}else {
				retorno.setMensagem("Entrada autorizada.");
			}
		}
		return retorno;
	}
	
}