package br.ueg.evolution.visao;

import com.vaadin.event.ShortcutAction.KeyCode;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.server.Page;
import com.vaadin.server.ThemeResource;
import com.vaadin.shared.Position;
import com.vaadin.ui.Button;
import com.vaadin.ui.Component;
import com.vaadin.ui.HorizontalLayout;
import com.vaadin.ui.Image;
import com.vaadin.ui.Label;
import com.vaadin.ui.Layout;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Notification.Type;
import com.vaadin.ui.PasswordField;
import com.vaadin.ui.TextField;
import com.vaadin.ui.VerticalLayout;

import br.ueg.evolution.modelo.Pessoa;
import br.ueg.evolution.utils.AutenticadorWeb;
import br.ueg.evolution.utils.Retorno;

public class LoginVisao extends VerticalLayout {
	private TextField usuario;
	private PasswordField senha;
	private TextField email;
	private Button entrar;
	private Button enviar;
	private Button voltar;
	private Button esqueciASenha;
	private AutenticadorWeb autenticador;
	private VerticalLayout conteudo;
	private Layout formLogin;
	private Layout formRecuperacao;

	public LoginVisao(){
		autenticador = AutenticadorWeb.getInstancia();
		conteudo = new VerticalLayout();
		conteudo.setWidth("35%");
		conteudo.setHeight("350px");
		conteudo.setStyleName("login-background");
		Component lay_image = new Image(null, new ThemeResource("House Logo fundo transparente.png"));
		lay_image.setWidth("100px");
		lay_image.setHeight("120px");
		lay_image.addStyleName("giv-logo");
		addComponents(conteudo, lay_image);
		montarLogin();
		setConteudo(formLogin);
	}
	
	public void setConteudo(Component c){
		conteudo.removeAllComponents();
		conteudo.addComponent(c);
	}

	public void montarLogin(){
		formLogin = new VerticalLayout();
		usuario = new TextField();	
		usuario.setPlaceholder("Usuário");
		usuario.setStyleName("centro");
		senha = new PasswordField();
		senha.setPlaceholder("Senha");
		senha.setStyleName("centro");
		entrar = new Button("Entrar");
		entrar.setStyleName("primary centro");
		entrar.setWidth("186px");
		entrar.setClickShortcut(KeyCode.ENTER);
		esqueciASenha = new Button("Esqueci a senha");
		esqueciASenha.setStyleName("link centro");
		esqueciASenha.setWidth("189px");
		Label principal = new Label("Login");
		principal.setStyleName("login-label");
		Label ajuda1 = new Label("Insira usuário e senha para acessar o GIV");
		ajuda1.setStyleName("login-ajuda");
		formLogin.addComponents(principal, ajuda1, usuario, senha, entrar, esqueciASenha);
		formLogin.setStyleName("retirar-padding");
		setFormLoginEventos();
	}
	
	public void montarRecuperacaoSenha(){
		conteudo.removeAllComponents();
		Label principal = new Label("Recuperar Senha");
		principal.setStyleName("recuperar-label");
		Label ajuda1 = new Label("Informe o seu e-mail de recuperação.");
		ajuda1.setStyleName("login-ajuda");
		email = new TextField();
		email.setPlaceholder("E-mail");
		email.setStyleName("centro-email");
		email.setWidth("270px");
		voltar = new Button("Voltar");
		enviar = new Button("Enviar");
		enviar.setStyleName("primary");
		enviar.setClickShortcut(KeyCode.ENTER);
		HorizontalLayout horizontalLayout = new HorizontalLayout(voltar, enviar);
		horizontalLayout.setStyleName("centro");
		formRecuperacao = new VerticalLayout(principal, ajuda1, email, horizontalLayout);
		formRecuperacao.setStyleName("retirar-padding");
		setFormRecuperacaoEventos();
	}

	public void setFormLoginEventos(){
		entrar.addClickListener(e ->{
			autenticar();
		});
		esqueciASenha.addClickListener(e ->{
			if(formRecuperacao == null){
				montarRecuperacaoSenha();
			}
			setConteudo(formRecuperacao);
		});
	}
	
	public void autenticar(){
		Retorno<Pessoa> ret = autenticador.autenticar(usuario.getValue(), senha.getValue());
		if(ret.isOk()) {
			MenuVisao menu = new MenuVisao();
			menu.controlarPermissoes();
			getUI().setContent(menu);
		}else{
			notificar(ret);
		}
	}
	
	public void setFormRecuperacaoEventos(){
		voltar.addClickListener(e ->{
			setConteudo(formLogin);
		});
		enviar.addClickListener(e ->{
			recuperarSenha();
		});
	}
	
	public void recuperarSenha(){
		Retorno<Pessoa> ret = autenticador.recuperarSenha(email.getValue());
		if(ret.isOk()) setConteudo(formLogin);
		email.clear();
		notificar(ret);
	}

	public void notificar(Retorno<Pessoa> ret) {
		if(ret != null) {
			Notification notificacao = null;
			if(ret.isOk()){
				notificacao = new Notification(ret.getMensagem(), Type.HUMANIZED_MESSAGE);
				notificacao.setIcon(VaadinIcons.CHECK);
			}else{
				notificacao = new Notification(ret.getMensagem(), Type.WARNING_MESSAGE);
				notificacao.setIcon(VaadinIcons.WARNING);
			}
			ret = null;
			notificacao.setDelayMsec(2000);
			notificacao.setPosition(Position.TOP_CENTER);
			notificacao.show(Page.getCurrent());
		}
	}
}
