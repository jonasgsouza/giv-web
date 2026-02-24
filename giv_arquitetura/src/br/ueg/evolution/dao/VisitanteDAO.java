package br.ueg.evolution.dao;

import br.ueg.evolution.dao.generico.DAOGenerico;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.modelo.Visitante;
import br.ueg.evolution.utils.Retorno;

public class VisitanteDAO  extends DAOGenerico<Visitante>{

	@SuppressWarnings("unchecked")
	public Retorno<Visitante> listarVisitante(Morador modelo) {
		Retorno<Visitante> ret = new Retorno<Visitante>(true);
		try{
			if(modelo == null){
				iniciarTransacao();
				ret.setLista(getSessao().createQuery("from " + Visitante.class.getSimpleName()).list());
				finalizarTransacao();
				return ret;
			}else{
				Class<?> superClasse = Visitante.class;
				StringBuilder condicoes = new StringBuilder();
				StringBuilder consulta = new StringBuilder();
				consulta.append("from " + superClasse.getSimpleName());

				if(modelo.getId_pessoa() != null)
					condicoes.append(" and " + "id_pessoa" + " = '" + modelo.getId_pessoa() + "'");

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

	public void iniciarTransacao(){
		super.iniciarTransacao();
	}

	public void cancelarTransacao(){
		super.cancelarTransacao();
	}

	public void finalizarTransacao(){
		super.finalizarTransacao();
	}

	@Override
	public Retorno<Visitante> inserir(Visitante modelo) {
		boolean closeSessao = (getSessao() == null);
		try{
			if(closeSessao) {
				iniciarTransacao();
			}
			getSessao().save(modelo);
			if(closeSessao) {
				finalizarTransacao();
			}
			return new Retorno<Visitante>(true, "Visitante cadastrado com sucesso");
		}catch(Exception e){
			if(closeSessao) {
				cancelarTransacao();
			}
			e.printStackTrace();
			return new Retorno<Visitante>(false,"Falha ao cadastrar");
		}
	}
	@Override
	public Retorno<Visitante> alterar(Visitante modelo) {
		
		boolean closeSessao = (getSessao() == null);
		try{
			
			if(closeSessao) {
				iniciarTransacao();
			}
			
			getSessao().update(modelo);
			
			if(closeSessao) {
				finalizarTransacao();
			}
			return new Retorno<Visitante>(true, "Visitante alterado com sucesso");
		}catch(Exception e){
			if(closeSessao) {
				cancelarTransacao();
			}
			e.printStackTrace();
			return new Retorno<Visitante>(false,"Falha ao alterar");
		}
	}

	public Retorno<Visitante> verificarPossuiVisitas(Visitante modelo) {
		Retorno<Visitante> ret = new Retorno<>(true);
		try{
			iniciarTransacao();
			Long numLinhas = (Long) getSessao().createQuery("select count(*) from Visita where id_visitante = "
					+ modelo.getId_visitante()).getSingleResult();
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
