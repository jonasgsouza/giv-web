package br.ueg.evolution.controle;

import br.ueg.evolution.controle.generico.Controle;
import br.ueg.evolution.dao.VisitanteDAO;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.modelo.Visitante;
import br.ueg.evolution.utils.ObjectUtils;
import br.ueg.evolution.utils.Retorno;

public class VisitanteControle extends Controle<Visitante, VisitanteDAO> {
	
	@Override
	protected Retorno<Visitante> verificarIntegridadeRelacional(Visitante modelo) {
		
		if(!dao.verificarPossuiVisitas(modelo).isOk()){
			modelo.setAtivo(false);
			return new Retorno<>(false);
		}else{
			return new Retorno<>(true);
		}
	}
	
	public Retorno<Visitante> listarVisitantes(Morador modelo){
		return dao.listarVisitante(modelo);
	}

	@Override
	public Retorno<Visitante> validar(Visitante modelo) {
		Retorno<Visitante> ret = super.validar(modelo);
		if(!ObjectUtils.isNullOrEmpty(modelo.getId_visitante())){
			String aux = modelo.getNome().replaceAll(" ", "");
			aux = aux.replaceAll("[áàéèíìóòúùãõÁÀÉÈÍÌÉÈÓÒÚÙâÂêÊîÎôÔûÛ]", "");
			aux = aux.replaceAll("[çÇ]", "");
			if(!aux.matches("^[a-zA-Z]+$*")){
				ret.setOk(false);
				ret.setMensagem("O campo nome deve conter apenas letras");
				return ret;
			}
			
		}
		return ret;
	}
	
	public void iniciarTransacao() {
		dao.iniciarTransacao();
	}
	
	public void cancelarTransacao(){
		dao.cancelarTransacao();
	}

	public void finalizarTransacao(){
		dao.finalizarTransacao();
	}
}
