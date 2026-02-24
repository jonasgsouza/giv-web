package br.ueg.evolution.controle;

import java.util.List;

import br.ueg.evolution.controle.generico.Controle;
import br.ueg.evolution.dao.TelefoneDAO;
import br.ueg.evolution.modelo.Telefone;
import br.ueg.evolution.utils.Retorno;

public class TelefoneControle extends Controle<Telefone, TelefoneDAO> {

	@Override
	protected Retorno<Telefone> verificarIntegridadeRelacional(Telefone modelo) {
		// TODO Auto-generated method stub
		return new Retorno<>(true);
	}
	
	public Retorno<Telefone> excluirTelefones(List<Telefone> telefones){
		return dao.excluirTelefones(telefones);
	}

	public Retorno<Telefone> adicionarTelefones(List<Telefone> telefones) {
		return dao.adicionarTelefones(telefones);
	}
}
