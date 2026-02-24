package br.ueg.evolution.controle;

import java.util.Calendar;
import java.util.Date;

import br.ueg.evolution.controle.generico.Controle;
import br.ueg.evolution.dao.VisitaDAO;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.modelo.Visita;
import br.ueg.evolution.utils.Retorno;

public class VisitaControle extends Controle<Visita, VisitaDAO>{

	@Override
	protected Retorno<Visita> verificarIntegridadeRelacional(Visita modelo) {
		return new Retorno<>(false);
	}

	public Retorno<Visita> listarVisitasPorMorador(Morador morador){
		return dao.listarVisitasPorMorador(morador);
	}

	@Override
	public Retorno<Visita> validar(Visita modelo) {
		Retorno<Visita> ret = super.validar(modelo);
		if(ret.isOk()){
			if(compararDatas(modelo.getDataInicialPrevista(), new Date(), true) < 0){
				return new Retorno<>(false, "A data inicial prevista não pode ser anterior ao dia atual");
			}
			if(compararDatas(modelo.getDataFinalPrevista(), modelo.getDataInicialPrevista(), false) <= 0){
				return new Retorno<>(false, "A data final prevista precisa ser maior que a inicial");
			}
		}
		return ret;
	}


	public int compararDatas(Date data1, Date data2, boolean removerHoras){
		data1 = getData(data1, removerHoras);
		data2 = getData(data2, removerHoras);
		return data1.compareTo(data2);
	}

	public Date getData(Date data, boolean removerHoras){
		Calendar c = Calendar.getInstance();
		c.setTime(data);
		c.set(Calendar.SECOND, 0);
		c.set(Calendar.MILLISECOND, 0);
		if(removerHoras){
			c.set(Calendar.HOUR_OF_DAY, 0);
			c.set(Calendar.HOUR, 0);
			c.set(Calendar.MINUTE, 0);
		}
		return c.getTime();
	}

}
