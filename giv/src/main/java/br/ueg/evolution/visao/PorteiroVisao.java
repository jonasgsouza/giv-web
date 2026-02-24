package br.ueg.evolution.visao;

import org.vaadin.inputmask.InputMask;

import com.vaadin.server.UserError;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Grid;
import com.vaadin.ui.HorizontalLayout;
import com.vaadin.ui.PasswordField;
import com.vaadin.ui.TextField;

import br.ueg.evolution.controle.PorteiroControle;
import br.ueg.evolution.modelo.GestorCondominio;
import br.ueg.evolution.modelo.Pessoa;
import br.ueg.evolution.modelo.Porteiro;
import br.ueg.evolution.utils.AutenticadorWeb;
import br.ueg.evolution.utils.ObjectUtils;
import br.ueg.evolution.utils.Retorno;

public class PorteiroVisao extends VisaoGenerica<Porteiro, PorteiroControle>{
	/**
	 * 
	 */
	private static final long serialVersionUID = -2308233610215280884L;
	/** Formulario*/
	private PasswordField senha;
	private PasswordField senhaConfirma;
	private PasswordField senhaAtual;
	private TextField cpf;
	private TextField nome;
	private CheckBox alterarSenha;
	private HorizontalLayout linha03;
	private String senhaAux;

	/** Botoes de Acao*/


	/** Grid */
	private GestorCondominio gestor;

	public PorteiroVisao(MenuVisao menu) {
		super(menu);
		gestor = (GestorCondominio) AutenticadorWeb.getInstancia().getPessoa("usuario").getModelo();
	}

	public Grid<Porteiro> getGrid() {
		Grid<Porteiro> grid = new Grid<>();
		grid.addColumn(Porteiro::getCpf_formatado).setCaption("CPF").setWidth(150);
		grid.addColumn(Porteiro::getNome).setCaption("Nome");
		grid.addColumn(p -> p.getAtivo() ? "Ativo" : "Inativo").setCaption("Situação");
		return grid;
	}

	public void adicionarCampos() {
		HorizontalLayout linha01 = new HorizontalLayout();
		HorizontalLayout linha02 = new HorizontalLayout();
		linha03 = new HorizontalLayout();
		cpf = instanciarTextField("CPF", true);
		cpf.setMaxLength(11);
		nome = instanciarTextField("Nome", true);
		nome.setMaxLength(40);
		senha = instanciarPasswordField("Senha", true);
		senha.setMaxLength(12);
		senhaConfirma = instanciarPasswordField("Confirmar Senha", true);
		senhaConfirma.setMaxLength(12);
		senhaAtual = instanciarPasswordField("Senha Atual", true);
		senhaAtual.setVisible(false);
		senhaAtual.setMaxLength(12);
		InputMask mascaraCPF = new InputMask("999.999.999-99");
		mascaraCPF.extend(cpf);
		mascaraCPF.setClearIncomplete(true);
		alterarSenha = new CheckBox();
		alterarSenha.setCaption("Alterar senha");
		alterarSenha.setValue(true);
		alterarSenha.setVisible(false);
		linha01.addComponents(cpf, nome); // Linha Cpf e nome
		linha02.addComponents(alterarSenha);
//		linha01.setWidth("420px");
//		linha02.setWidth("420px");
//		linha03.setWidth("420px");
		linha03.addComponents(senhaAtual, senha, senhaConfirma); // Linha senhas
		form.addComponents(linha01, linha02, linha03);
	}

	@Override
	protected void setEventosForm() {
		super.setEventosForm();
		alterarSenha.addValueChangeListener(event ->{
			linha03.setVisible(event.getValue());
			if(persistido()){
				senhaAtual.setVisible(event.getValue());
			}
			binder.forField(senha).bind("senha");
			binder.forField(senhaConfirma).bind("senha");
			senha.clear();
			senhaConfirma.clear();
			senhaAtual.clear();
			senhaAtual.setComponentError(null);
			binder.forField(senha).asRequired("").bind("senha");
			binder.forField(senhaConfirma).asRequired("").bind("senha");
			if(alterarSenha.isVisible() && !event.getValue()){
				senha.setValue(senhaAux);
				senhaConfirma.setValue(senhaAux);
			}
		});
		senhaAtual.addValueChangeListener(e ->{
			if(ObjectUtils.isNullOrEmpty(senhaAtual.getValue())){
				senhaAtual.setComponentError(new UserError(""));
			}else{
				senhaAtual.setComponentError(null);				
			}
		});
	}

	@Override
	protected void configurarBinder() {
		binder.forField(cpf).asRequired("").bind("cpf");
		binder.forField(senha).asRequired("").bind("senha");
		binder.forField(senhaConfirma).asRequired("").bind("senha");
		binder.forField(nome).asRequired("").bind("nome");
	}
	
	@Override
	public void inserir() {
		if(!senha.getValue().equals(senhaConfirma.getValue())){
			notificar(new Retorno<>(false, "As senhas informadas não correspondem"));
		}else{
			modelo.setGestor(gestor);
			super.inserir();
		}
	}

	@Override
	protected boolean persistido() {
		return !ObjectUtils.isNullOrEmpty(modelo.getId_pessoa());
	}

	@Override
	public void editar() {
		super.editar();
		boolean somenteLeitura = !habilitarEdicao.getValue();
		alterarSenha.setVisible(persistido());
		alterarSenha.setReadOnly(somenteLeitura);
		alterarSenha.setValue(!persistido());
		senhaConfirma.setReadOnly(somenteLeitura);
		if(persistido()){
			senha.setCaption("Nova Senha");
			cpf.setReadOnly(true);
			gravar.setVisible(modelo.getAtivo());
			ativar.setVisible(!modelo.getAtivo());
			excluir.setVisible(modelo.getAtivo());
			habilitarEdicao.setReadOnly(!modelo.getAtivo());
		}else{
			senha.setCaption("Senha");
			cpf.setReadOnly(somenteLeitura);
			gravar.setVisible(true);
			ativar.setVisible(false);
			excluir.setVisible(false);
		}
	}

	@Override
	public void alterar() {
		if(ObjectUtils.isNullOrEmpty(senhaAtual.getValue())){
			senhaAtual.setComponentError(new UserError(""));
		}
		if(!senhaAtual.getValue().equals(senhaAux) && alterarSenha.getValue()){
			notificar(new Retorno<>(false, "A senha atual informada está incorreta"));
			return;
		}
		if(!senha.getValue().equals(senhaConfirma.getValue())){
			notificar(new Retorno<>(false, "As senhas informadas não correspondem"));
		}else{
			modelo.setGestor(gestor);
			super.alterar();
		}
	}

	@Override
	public void setModelo(Porteiro modelo) {
		senhaAux = modelo.getSenha();
		super.setModelo(modelo);
	}

	@Override
	public void ativar() {
		modelo.setAtivo(true);
		Retorno<Porteiro> ret =  controle.alterar(modelo);
		if(ret.isOk()){
			ret.setMensagem("Porteiro ativado com sucesso");
			editar();
		}
		notificar(ret);
	}

	@Override
	protected boolean ativo(Porteiro modelo) {
		// TODO Auto-generated method stub
		return modelo.getAtivo();
	}

}