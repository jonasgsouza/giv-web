package br.ueg.evolution.controle;

import br.com.caelum.stella.validation.CPFValidator;
import br.ueg.evolution.controle.generico.Controle;
import br.ueg.evolution.dao.PorteiroDAO;
import br.ueg.evolution.modelo.Porteiro;
import br.ueg.evolution.utils.ObjectUtils;
import br.ueg.evolution.utils.Retorno;

public class PorteiroControle extends Controle<Porteiro, PorteiroDAO> {

	@Override
	protected Retorno<Porteiro> verificarIntegridadeRelacional(Porteiro modelo) {
		if(!dao.verificarSeAutorizouEntradas(modelo).isOk()){
			modelo.setAtivo(false);
			return new Retorno<Porteiro>(false);
		}else{
			return new Retorno<Porteiro>(true);
		}
	}

	@Override
	public Retorno<Porteiro> validar(Porteiro modelo) {
		Retorno<Porteiro> ret = super.validar(modelo);
		if(ret.isOk()){
			if(modelo.getCpf().length() != 11){
				ret.setOk(false);
				ret.setMensagem("O CPF dever· ter 11 (onze) dÌgitos");
				return ret;
			}
			CPFValidator cpfValidator = new CPFValidator();
			if(!cpfValidator.invalidMessagesFor(modelo.getCpf()).isEmpty()){
				ret.setOk(false);
				ret.setMensagem("O CPF informado est· incorreto");
				return ret;
			}
			String numRegex   = ".*[0-9].*";
			String alphaRegex = ".*[a-zA-Z].*";
			String aux = modelo.getNome().replaceAll(" ", "");
			aux = aux.replaceAll("[·‡ÈËÌÏÛÚ˙˘„ı¡¿…»ÕÃ…»”“⁄Ÿ‚¬Í ÓŒÙ‘˚€]", "");
			aux = aux.replaceAll("[Á«]", "");
			if(!aux.matches("^[a-zA-Z]+$*")){
				ret.setOk(false);
				ret.setMensagem("O campo nome deve conter apenas letras");
				return ret;
			}
			if(modelo.getSenha().length() < 6){
				ret.setOk(false);
				ret.setMensagem("A senha dever· conter no mÌnimo 6 (seis) caracteres.");
				return ret;
			}
			if (!modelo.getSenha().matches(numRegex)) {
				ret.setOk(false);
				ret.setMensagem("A senha dever· conter pelo menos um n˙mero.");
			}
			if (!modelo.getSenha().matches(alphaRegex)) {
				ret.setOk(false);
				ret.setMensagem("A senha dever· conter pelo menos uma letra.");
			}
			if(ObjectUtils.isNullOrEmpty(modelo.getId_pessoa())){
				Retorno<Porteiro> retBusca = buscarPorCPF(modelo.getCpf());
				if(retBusca.isOk()){
					if(!ObjectUtils.isNullOrEmpty(retBusca.getLista())){
						ret.setOk(false);
						ret.setMensagem("O CPF informado j· est· cadastrado.");
					}
				}else{
					ret = retBusca;
				}
			}
		}
		return ret;
	}

	public Retorno<Porteiro> buscarPorCPF(String cpf){
		return dao.buscarPorCPF(cpf);
	}


}
