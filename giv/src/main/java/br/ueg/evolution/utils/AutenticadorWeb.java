package br.ueg.evolution.utils;

import com.vaadin.server.VaadinSession;

import br.ueg.evolution.modelo.Pessoa;

public class AutenticadorWeb extends Autenticador<Pessoa> {
	public static AutenticadorWeb instancia;
	
	private AutenticadorWeb() {
	}
	
	public static AutenticadorWeb getInstancia(){
		if(instancia == null){
			instancia = new AutenticadorWeb();
		}
		return instancia;
	}

	@Override
	public Retorno<Pessoa> salvarSessao(Pessoa pessoa) {
		VaadinSession.getCurrent().setAttribute("usuario", pessoa);
		return new Retorno<>(true);
	}

	@Override
	public void finalizarSessao(String identificador) {
		VaadinSession.getCurrent().setAttribute(identificador, null);
	}

	@Override
	public Retorno<Pessoa> getPessoa(String identificador) {
		return new Retorno<>(true,"", (Pessoa) VaadinSession.getCurrent().getAttribute(identificador));
	}

	public Retorno<Pessoa> autenticar(String usuario, String senha) {
		Retorno<Pessoa> ret = super.autenticar(usuario, senha);
		if(ret.isOk() && ret.getLista().get(0).getTipo().equals("M")){
			return new Retorno<Pessoa>(false, "Usuário ou senha incorretos.");
		}
		return ret;
	}

	@Override
	protected String getTabela() {
		return "Pessoa";
	}

}
