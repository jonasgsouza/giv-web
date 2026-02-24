package br.ueg.evolution.controle;

import br.ueg.evolution.controle.generico.Controle;
import br.ueg.evolution.dao.MotivoDAO;
import br.ueg.evolution.modelo.Motivo;
import br.ueg.evolution.utils.Retorno;

public class MotivoControle  extends Controle<Motivo, MotivoDAO>{

	@Override
	protected Retorno<Motivo> verificarIntegridadeRelacional(Motivo modelo) {
		return new Retorno<>(true);
	}
}
