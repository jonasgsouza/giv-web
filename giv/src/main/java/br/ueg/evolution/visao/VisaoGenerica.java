package br.ueg.evolution.visao;

import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;

import com.vaadin.data.Binder;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.server.Page;
import com.vaadin.shared.Position;
import com.vaadin.ui.AbstractOrderedLayout;
import com.vaadin.ui.Button;
import com.vaadin.ui.CheckBox;
import com.vaadin.ui.Component;
import com.vaadin.ui.Grid;
import com.vaadin.ui.Grid.Column;
import com.vaadin.ui.HorizontalLayout;
import com.vaadin.ui.Label;
import com.vaadin.ui.Layout;
import com.vaadin.ui.Notification;
import com.vaadin.ui.Notification.Type;
import com.vaadin.ui.PasswordField;
import com.vaadin.ui.TextField;
import com.vaadin.ui.VerticalLayout;

import br.ueg.evolution.controle.generico.Controle;
import br.ueg.evolution.utils.ObjectUtils;
import br.ueg.evolution.utils.Retorno;
import br.ueg.evolution.visao.confirmacao.Confirmacao;

@SuppressWarnings("serial")
public abstract class VisaoGenerica<M, C extends Controle<M, ?>> extends VerticalLayout {

	protected MenuVisao menu;
	protected M modelo;
	protected C controle;
	protected Layout form;
	protected Layout telaListagem;
	protected Binder<M> binder;
	protected Retorno<M> retorno;
	
	protected Button adicionar;
	protected Grid<M> grid;
	protected String nomeModelo;
	protected CheckBox habilitarEdicao ;
	protected Button gravar;	
	protected Button cancelar;
	protected Button excluir;
	protected Button ativar;

	protected TextField filtro;
	protected CheckBox showInativos;
	
	protected List<M> lista;
	protected List<M> listaAll;
	@SuppressWarnings("unchecked")
	public VisaoGenerica(MenuVisao menu) {
		this.menu = menu;
		try {
			modelo = getNovoModelo();
			nomeModelo = modelo.getClass().getSimpleName();
			controle = ((Class<C>) ((ParameterizedType) 
					(getClass().getGenericSuperclass())).getActualTypeArguments()[1]).newInstance();
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		}
		binder = new Binder<M>((Class<M>) modelo.getClass());
		montarListagem();
		setConteudo(telaListagem);
	}

	public TextField instanciarTextField(String caption, boolean required, Integer maxlength) {
		TextField textField = new TextField();
		textField.setCaption(caption);
		textField.setCaptionAsHtml(true);
		textField.setRequiredIndicatorVisible(required);
		if(maxlength != null) {
			textField.setMaxLength(maxlength);
		}
		return textField;
	}
	public TextField instanciarTextField(String caption, boolean required) {
		return instanciarTextField(caption, required, null);
	}

	public PasswordField instanciarPasswordField(String caption, boolean required) {
		PasswordField field = new PasswordField();
		field.setCaption(caption);
		field.setCaptionAsHtml(true);
		field.setRequiredIndicatorVisible(required);

		return field;
	}

	public Button instanciarButton(String caption, String styleName) {
		Button button = new Button();
		button.setCaption(caption);
		button.setCaptionAsHtml(true);
		if(styleName != null) {
			button.setStyleName(styleName);
		}

		return button;
	}
	
	public void notificar(Retorno<M> ret) {
		notificar(ret, 1700);
	}
	
	public void notificar(Retorno<M> ret, int delayMsec) {
		retorno = ret;
		if(retorno != null) {
			Notification notificacao = null;
			if(retorno.isOk()){
				notificacao = new Notification(retorno.getMensagem(), Type.HUMANIZED_MESSAGE);
				notificacao.setIcon(VaadinIcons.CHECK);
			}else{
				notificacao = new Notification(retorno.getMensagem(), Type.WARNING_MESSAGE);
				notificacao.setIcon(VaadinIcons.WARNING);
			}
			retorno = null;
			notificacao.setDelayMsec(delayMsec);
			notificacao.setPosition(Position.TOP_CENTER);
			notificacao.show(Page.getCurrent());
			notificacao.setHtmlContentAllowed(true);
		}
	}

	public void inserir(){
		Retorno<M> ret = null;
		if(!binder.validate().isOk()){
			ret = new Retorno<>(false);
			ret.setMensagem("Preencha os campos em destaque");
		}else{
			ret = controle.inserir(modelo);
			if(ret.isOk()){
				if(lista != null)
					lista.add(modelo);
				atualizarGrid();
				setConteudo(telaListagem);
			}
		}
		notificar(ret);
	}

	public void listar(){
		Retorno<M> ret = controle.listar(null);
		if(!ret.isOk()){
			notificar(ret);
		}else {
			listaAll = new ArrayList<>();
			lista    = new ArrayList<>();
			for (M model : ret.getLista()) {
				if(ativo(model)) {
					lista.add(model);
				}
				
				listaAll.add(model);
			}
		}
	}

	protected abstract boolean ativo(M modelo);
	
	public void alterar(){
		Retorno<M> ret = null;
		if(!binder.validate().isOk()){
			ret = new Retorno<>(false);
			ret.setMensagem("Preencha os campos em destaque");
		}else{
			ret = controle.alterar(modelo);
			notificar(ret);
			if(ret.isOk()){
				setConteudo(telaListagem);
				atualizarGrid();
				if(habilitarEdicao != null)
					habilitarEdicao.setValue(false);
			}
		}
		notificar(ret);
	}

	public void excluir(){
		retorno = controle.excluir(modelo);
		if(retorno.isOk()) {
			lista.remove(modelo);
			atualizarGrid();
			setConteudo(telaListagem);
		}
		notificar(retorno);
	}

	protected void montarListagem(){
		telaListagem = new VerticalLayout();
		telaListagem.setSizeUndefined();
		((AbstractOrderedLayout) telaListagem).setMargin(false);
		adicionar = new Button();
		adicionar.setCaption("Adicionar " + nomeModelo);
		adicionar.setIcon(VaadinIcons.PLUS);
		adicionar.addStyleName("primary btn-down");
		
		if(showInativos == null) {
			showInativos = new CheckBox("Visualizar inativos");
		}
		
		//showInativos.addStyleName("check-down pull-right");
		if(filtro == null) {
			filtro = instanciarTextField("Filtrar", false);	
		}

		telaListagem.addComponent(adicionar);
		HorizontalLayout linha = new HorizontalLayout();
		linha.addComponents(filtro);
		
		//telaListagem.addComponent(linha);
		telaListagem.setCaption(nomeModelo);
		grid = getGrid();
		telaListagem.addComponent(grid);
		telaListagem.addComponent(showInativos);
		listar();
		//lista = controle.listar(null).getLista();
		grid.setItems(lista);
		telaListagem.addStyleName("my-form-template");
		setEventosGrid();
	}

	protected void montarForm(){
		form = new VerticalLayout();
		form.setCaption(nomeModelo);
		form.addStyleName("form-section");
		adicionarCampos();
		HorizontalLayout linha04 = new HorizontalLayout();
		habilitarEdicao = new CheckBox();
		habilitarEdicao.setCaption("Habilitar edição");
		habilitarEdicao.setValue(true);
		Label helpLabel = new Label();
		helpLabel.setCaption("<span class=\"v-required-field-indicator\" aria-hidden=\"true\">* Campos obrigatórios</span> ");
		helpLabel.setCaptionAsHtml(true);
		helpLabel.addStyleName("pull-rigth");
		linha04.addComponents(habilitarEdicao, helpLabel);
		HorizontalLayout buttons = new HorizontalLayout();
		ativar = instanciarButton("Ativar", "friendly"); 
		ativar.setVisible(false);
		ativar.setIcon(VaadinIcons.CHECK);
		gravar 		= instanciarButton("Salvar", "friendly");
		gravar.setIcon(VaadinIcons.EDIT);
		cancelar 	= instanciarButton("Cancelar", null);
		excluir 	= instanciarButton("Excluir", "danger");
		excluir.setIcon(VaadinIcons.CLOSE);
		excluir.setVisible(false);
		buttons.addComponents(ativar, gravar, excluir, cancelar);
		form.addComponents(linha04, buttons);
		configurarBinder();
		binder.bindInstanceFields(this);
		setEventosForm();
	}


	protected abstract Grid<M> getGrid();

	protected void setEventosGrid(){
		if(adicionar != null) {
			adicionar.addClickListener(e ->{
				exibirForm(getNovoModelo());
				habilitarEdicao.setValue(true);
			});	
		}
		
		if(grid != null) {
			grid.addItemClickListener(e->{
				exibirForm(e.getItem());
				if(habilitarEdicao.getValue()){
					habilitarEdicao.setValue(false);
				}else{
					editar();
				}
			});	
		}
		
		
		if(showInativos != null) {
			showInativos.addValueChangeListener(e ->{
				
				if(e.getValue()) {
					grid.setItems(listaAll);
				}else {
					grid.setItems(lista);
				}
			});
		}
		
		if(filtro != null) {
			filtro.addValueChangeListener(e -> {
				
			});			
		}

	}
	
	protected void atualizarGrid(){
		
		listar();

		if(showInativos != null) {
			if(showInativos.getValue()) {
				grid.setItems(listaAll);	
			}else {
				grid.setItems(lista);
			}	
		}
		
		if(filtro != null)
			filtro.clear();
	}

	protected void setEventosForm(){
		
		if(habilitarEdicao != null) {
			habilitarEdicao.addValueChangeListener(e ->{
				editar();
			});	
		}
		
		if(excluir != null) {
			excluir.addClickListener(e -> {
				new Confirmacao("Deseja excluir este " + nomeModelo + "?", "excluir", this).exibir();
			});	
		}
		
		if(gravar != null) {
			gravar.addClickListener(e -> {
				if(persistido()) {
					new Confirmacao("Deseja alterar este " + nomeModelo + "?", "alterar", this).exibir();
				}else {
					inserir();
				}
			});	
		}
		
		if(cancelar != null) {
			cancelar.addClickListener(e -> {
				setConteudo(telaListagem);
				atualizarGrid();
				if(habilitarEdicao != null)
					habilitarEdicao.setValue(!persistido());
			});	
		}
		
		if(ativar != null) {
			ativar.addClickListener(e ->{
				new Confirmacao("Deseja ativar este " + nomeModelo + "?", "ativar", this).exibir();
			});	
		}
		
	}
	
	public abstract void ativar();
	
	public void editar(){
		boolean somenteLeitura = !habilitarEdicao.getValue();
		binder.setReadOnly(somenteLeitura);
		excluir.setVisible(persistido());
		excluir.setEnabled(somenteLeitura);
		gravar.setEnabled(!somenteLeitura);
	}

	protected abstract boolean persistido();
	
	protected abstract void adicionarCampos();

	protected void setConteudo(Component c){
		removeAllComponents();
		addComponent(c);
	}

	public M getModelo() {
		return modelo;
	}

	public void setModelo(M modelo) {
		this.modelo = modelo;
		binder.setBean(modelo);
	}

	protected abstract void configurarBinder();


	public C getControle() {
		return controle;
	}

	public void setControle(C controle) {
		this.controle = controle;
	}
	
	public void exibirForm(M modelo){
		if(form == null) montarForm();
		setModelo(modelo);
		setConteudo(form);
	}
	
	@SuppressWarnings("unchecked")
	public M getNovoModelo(){
		try {
			return ((Class<M>) ((ParameterizedType) 
					(getClass().getGenericSuperclass())).getActualTypeArguments()[0]).newInstance();
		} catch (InstantiationException | IllegalAccessException e) {
			e.printStackTrace();
			return null;
		}
	}


	public MenuVisao getMenu() {
		return menu;
	}


	public void setMenu(MenuVisao menu) {
		this.menu = menu;
	}

}
