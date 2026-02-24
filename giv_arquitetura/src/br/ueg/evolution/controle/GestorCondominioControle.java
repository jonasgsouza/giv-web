package br.ueg.evolution.controle;

import br.ueg.evolution.controle.generico.Controle;
import br.ueg.evolution.dao.GestorCondominioDAO;
import br.ueg.evolution.modelo.GestorCondominio;
import br.ueg.evolution.utils.Retorno;

public class GestorCondominioControle extends Controle<GestorCondominio, GestorCondominioDAO> {

	@Override
	protected Retorno<GestorCondominio> verificarIntegridadeRelacional(GestorCondominio modelo) {
//		if(modelo.getPorteiros() != null && modelo.getPorteiros().size() > 0){
//			modelo.setAtivo(false);
//			return new Retorno<GestorCondominio>(false);
//		}
		return new Retorno<GestorCondominio>(true);
	}

}
