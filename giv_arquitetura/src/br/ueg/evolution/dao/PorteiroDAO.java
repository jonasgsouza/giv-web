package br.ueg.evolution.dao;

import br.ueg.evolution.dao.generico.DAOGenerico;
import br.ueg.evolution.modelo.Porteiro;
import br.ueg.evolution.utils.Retorno;

public class PorteiroDAO extends DAOGenerico<Porteiro>{

/*	@SuppressWarnings("unchecked")
	public Retorno<Porteiro> buscarPorCPF(String cpf){
		Retorno<Porteiro> ret = new Retorno<>(true);
		try{
			iniciarTransacao();
			ret.setLista(getSessao().createQuery("from Porteiro where cpf = '" + cpf + "'").list());
			finalizarTransacao();
		}catch(Exception e){
			e.printStackTrace();
			cancelarTransacao();
			ret.setOk(false);
			ret.setMensagem(e.getMessage());
		}
		return ret;	
	}
*/
	public Retorno<Porteiro> verificarSeAutorizouEntradas(Porteiro porteiro){
		Retorno<Porteiro> ret = new Retorno<>(true);
		try{
			iniciarTransacao();
			Long numLinhas = (Long) getSessao().createQuery("select count(*) from Controle where porteiro = "
					+ porteiro.getId_pessoa()).getSingleResult();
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
