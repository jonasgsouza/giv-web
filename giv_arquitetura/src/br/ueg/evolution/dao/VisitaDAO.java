package br.ueg.evolution.dao;

import br.ueg.evolution.dao.generico.DAOGenerico;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.modelo.Visita;
import br.ueg.evolution.utils.Retorno;

public class VisitaDAO extends DAOGenerico<Visita>{

	@SuppressWarnings("unchecked")
	public Retorno<Visita> listarVisitasPorMorador(Morador morador){
		Retorno<Visita> ret = new Retorno<>(true);
		try{
			iniciarTransacao();
			ret.setLista(getSessao().createQuery("from Visita where morador = " + morador.getId_pessoa()).list());
			finalizarTransacao();
			return ret;
		}catch(Exception e){
			cancelarTransacao();
			ret.setOk(false);
			ret.setMensagem(e.getMessage());
		}
		return ret;
	}

}
