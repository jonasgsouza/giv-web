package br.ueg.evolution.utils;

import org.apache.commons.validator.routines.EmailValidator;
import org.hibernate.Session;

import br.ueg.evolution.modelo.Pessoa;

public abstract class Autenticador<T extends Pessoa> {
	
	protected abstract String getTabela();

	@SuppressWarnings("unchecked")
	public Retorno<T> autenticar(String usuario, String senha){
		if(ObjectUtils.isNullOrEmpty(usuario) || ObjectUtils.isNullOrEmpty(senha)) return new Retorno<>(false, "Usuário ou senha incorretos.");
		Retorno<T> retorno = new Retorno<>(false);
		try{
			iniciarTransacao();
			retorno.setLista(getSessao().createQuery("from " + getTabela() + " where usuario = '" + usuario + "'").list());
			finalizarTransacao();
			if(retorno.getLista().isEmpty()){
				return new Retorno<>(false, "Usuário ou senha incorretos.");
			}
			Pessoa p = retorno.getLista().get(0);
			if(!p.getAtivo()){
				return new Retorno<>(false, "Este usuário está bloqueado. Favor entrar em contato com o gestor do condomínio.");
			}
			if(!p.getSenha().equals(senha)){
				return new Retorno<>(false, "Usuário ou senha estão incorretos.");
			}
			Retorno<T> ret = salvarSessao((T) p);
			if(ret.isOk()){
				retorno.setOk(true);
				retorno.setMensagem(ret.getMensagem());
			}
			return retorno;
		}catch(Exception e){
			cancelarTransacao();
			e.printStackTrace();
			return new Retorno<>(false,e.getMessage());
		}
	}

	public abstract Retorno<T> salvarSessao(T t);

	public abstract void finalizarSessao(String identificador);

	public abstract Retorno<T> getPessoa(String identificador);


	@SuppressWarnings("unchecked")
	public Retorno<T> recuperarSenha(String email){
		Retorno<T> retorno = new Retorno<>(false);
		if(!EmailValidator.getInstance().isValid(email)){
			retorno.setMensagem("Informe um e-mail válido.");
			return retorno;
		}
		try{
			iniciarTransacao();
			//retorno.setLista(getSessao().createQuery("from Porteiro where email = '" + email + "'").list());
			retorno.setLista(getSessao().createQuery("from " + getTabela() + " where email = '" + email + "'").list());
			finalizarTransacao();
			if(!retorno.getLista().isEmpty()){
				Pessoa p = retorno.getLista().get(0);
				String mensagem = 
					"<html>"
						+ "<head>"
						+ "<style>"
							+ "p {font-size: 0.65em;}"
						+ "</style>"
						+ "</head>"
						+ "<body>"
							+"Esse é o seu usuário: " + p.getUsuario()
							+ "<br> Essa é a sua senha: " + p.getSenha() + "<br>"
							+ "<br>--<br>"
							+ "<strong>Gestão Informatizada de Visitas - GIV</strong>"
							+ "<p>Desenvolvido por Evolution SoftwareHouse</p>"
							//+ "<img src=\"" + realPath + "House Logo fundo transparente.png style=\"width:50px;height:60px;\""
						+ "</body>"
					+ "</html>";
				new Thread(new EnviaEmail(email, mensagem, "Recuperação de senha")).start();
				retorno.setOk(true);
				retorno.setMensagem("Sua senha foi enviada para o seu e-mail.");
				return retorno;
			}else{
				retorno.setMensagem("O e-mail informado não existe no sistema.");
			}
		}catch(Exception e){
			cancelarTransacao();
			e.printStackTrace();
			retorno.setMensagem(e.getMessage());
		}
		return retorno;
	}

	protected void iniciarTransacao(){
		HibernateUtils.getInstancia().iniciarTransacao();
	}

	protected void cancelarTransacao(){
		HibernateUtils.getInstancia().cancelarTransacao();
	}

	protected void finalizarTransacao(){
		HibernateUtils.getInstancia().finalizarTransacao();
	}

	protected Session getSessao(){
		return HibernateUtils.getInstancia().getSessao();
	}
}
