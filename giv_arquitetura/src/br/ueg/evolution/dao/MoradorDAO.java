package br.ueg.evolution.dao;

import br.ueg.evolution.dao.generico.DAOGenerico;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.utils.Retorno;

public class MoradorDAO extends DAOGenerico<Morador> {

	public Retorno<Morador> verificarPossuiVisitantes(Morador modelo) {
		Retorno<Morador> ret = new Retorno<>(true);
		try{
			iniciarTransacao();
			Long numLinhas = (Long) getSessao().createQuery("select count(*) from Visitante where id_pessoa = "
					+ modelo.getId_pessoa()).getSingleResult();
			if(numLinhas > 0){
				ret.setOk(false);
			}
			finalizarTransacao();
			return ret;
		}catch(Exception e){
			e.printStackTrace();
			ret.setOk(false);
			ret.setMensagem(e.getMessage());
			return ret;
		}
	}
}
