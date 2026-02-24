package br.ueg.evolution.dao;

import java.util.List;

import br.ueg.evolution.dao.generico.DAOGenerico;
import br.ueg.evolution.modelo.Telefone;
import br.ueg.evolution.utils.ObjectUtils;
import br.ueg.evolution.utils.Retorno;

public class TelefoneDAO  extends DAOGenerico<Telefone>{

	public Retorno<Telefone> excluirTelefones(List<Telefone> telefones) {

		try {
			iniciarTransacao();

			for (Telefone telefone : telefones) {
				getSessao().delete(telefone);
			}	
			finalizarTransacao();
			return new Retorno<Telefone>(true,"Telefones excluídos com sucesso.");

		} catch (Exception e) {
			cancelarTransacao();
			return new Retorno<Telefone>(false,"Falha ao excluir os telefones");
		}
	}

	public Retorno<Telefone> adicionarTelefones(List<Telefone> telefones) {

		try {
			iniciarTransacao();

			for (Telefone telefone : telefones) {
				if(ObjectUtils.isNullOrEmpty(telefone.getId_telefone())) {
					getSessao().save(telefone);	
				}else {
					getSessao().update(telefone);
				}

			}	
			finalizarTransacao();
			return new Retorno<Telefone>(true,"Telefones excluídos com sucesso.");

		} catch (Exception e) {
			cancelarTransacao();
			return new Retorno<Telefone>(false,"Falha ao excluir os telefones");
		}
	}
}
