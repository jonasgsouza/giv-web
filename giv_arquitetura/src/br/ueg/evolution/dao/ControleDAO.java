package br.ueg.evolution.dao;

import br.ueg.evolution.dao.generico.DAOGenerico;
import br.ueg.evolution.modelo.Controle;
import br.ueg.evolution.modelo.Visita;
import br.ueg.evolution.modelo.Visitante;
import br.ueg.evolution.utils.Retorno;

public class ControleDAO extends DAOGenerico<Controle> {

	@SuppressWarnings("unchecked")
	public Retorno<Visita> pesquisarVisita(Visita modelo) {
		Retorno<Visita> ret = new Retorno<Visita>(true);
		try{
			if(modelo == null){
				iniciarTransacao();
				ret.setLista(getSessao().createQuery("from " + Visita.class.getSimpleName()).list());
				finalizarTransacao();
				return ret;
			}else{
				Class<?> superClasse = Visita.class;
				StringBuilder condicoes = new StringBuilder();
				StringBuilder consulta = new StringBuilder();
				consulta.append("from " + superClasse.getSimpleName());

				if(modelo.getId() != null)
					condicoes.append(" and " + "id" + " = '" + modelo.getId() + "'");

				if(condicoes.length() > 0){
					consulta.append(" where ");
					consulta.append(condicoes.substring(5));
				}
				iniciarTransacao();
				//System.out.println(consulta);
				ret.setLista(getSessao().createQuery(consulta.toString()).list());
				finalizarTransacao();
			}
		}catch(Exception e){
			cancelarTransacao();
			ret.setOk(false);
			ret.setMensagem(e.getMessage());
		}
		return ret;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public Retorno<Controle> listar(Controle modelo) {
		Retorno<Controle> ret = new Retorno<Controle>(true);
		try{
			if(modelo == null){
				iniciarTransacao();
				ret.setLista(getSessao().createQuery("from " + Controle.class.getSimpleName()).list());
				finalizarTransacao();
				return ret;
			}else{
				Class<?> superClasse = Controle.class;
				StringBuilder condicoes = new StringBuilder();
				StringBuilder consulta = new StringBuilder();
				consulta.append("from " + superClasse.getSimpleName());

				if(modelo.getVisita() != null)
					condicoes.append(" and " + "id_visita" + " = '" + modelo.getVisita().getId() + "'");

				if(modelo.getPorteiro() != null)
					condicoes.append(" and " + "id_porteiro" + " = '" + modelo.getPorteiro().getId_pessoa() + "'");

				if(condicoes.length() > 0){
					consulta.append(" where ");
					consulta.append(condicoes.substring(5));
				}
				iniciarTransacao();
				//System.out.println(consulta);
				ret.setLista(getSessao().createQuery(consulta.toString()).list());
				finalizarTransacao();
			}
		}catch(Exception e){
			cancelarTransacao();
			ret.setOk(false);
			ret.setMensagem(e.getMessage());
		}
		return ret;
	}
}
