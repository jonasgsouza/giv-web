package br.ueg.evolution.controle;

import br.com.caelum.stella.validation.CPFValidator;
import br.ueg.evolution.controle.generico.Controle;
import br.ueg.evolution.dao.MoradorDAO;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.utils.ObjectUtils;
import br.ueg.evolution.utils.Retorno;

public class MoradorControle extends Controle<Morador, MoradorDAO>  {

	@Override
	public Retorno<Morador> verificarIntegridadeRelacional(Morador modelo) {
		if(!dao.verificarPossuiVisitantes(modelo).isOk()){
			modelo.setAtivo(false);
			return new Retorno<>(false);
		}else{
			return new Retorno<>(true);
		}
	}

	public Retorno<Morador> buscarPorCPF(String cpf){
		return dao.buscarPorCPF(cpf);
	}

	@Override
	public Retorno<Morador> validar(Morador modelo) {
		Retorno<Morador> ret = super.validar(modelo);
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

			if(!ObjectUtils.isNullOrEmpty(modelo.getId_pessoa())){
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
			}
			String email = modelo.getEmail();

			if( ! email.contains("@")) {
				ret.setOk(false);
				ret.setMensagem("O e-mail digitado est· incorreto. Falta o \"@\"");
				return ret;
			}

			if( email.indexOf("@") == 0) {
				ret.setOk(false);
				ret.setMensagem("O e-mail digitado est· incorreto. Falta conte˙do antes do \"@\"");
				return ret;
			}

			String subemail = email.substring(email.indexOf("@") , email.length());
			if( ! subemail.toLowerCase().contains(".com".toLowerCase())) {
				ret.setOk(false);
				ret.setMensagem("O e-mail digitado est· incorreto. Falta conte˙do depois do \"@\"");
				return ret;
			}

			if(subemail.equalsIgnoreCase("@.com")) {
				ret.setOk(false);
				ret.setMensagem("O e-mail digitado est· incorreto. Falta conte˙do depois do \"@\" e antes do \".com\"");
				return ret;
			}

			if(ObjectUtils.isNullOrEmpty(modelo.getId_pessoa())){
				Retorno<Morador> retBusca = buscarPorCPF(modelo.getCpf());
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
}
