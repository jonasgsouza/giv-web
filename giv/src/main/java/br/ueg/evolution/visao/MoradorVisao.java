package br.ueg.evolution.visao;

import java.util.ArrayList;
import java.util.List;

import org.vaadin.inputmask.InputMask;

import com.vaadin.icons.VaadinIcons;
import com.vaadin.ui.Button;
import com.vaadin.ui.Grid;
import com.vaadin.ui.HorizontalLayout;
import com.vaadin.ui.TextField;
import com.vaadin.ui.VerticalLayout;
import com.vaadin.ui.renderers.ButtonRenderer;

import br.ueg.evolution.controle.MoradorControle;
import br.ueg.evolution.controle.TelefoneControle;
import br.ueg.evolution.modelo.GestorCondominio;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.modelo.Pessoa;
import br.ueg.evolution.modelo.Telefone;
import br.ueg.evolution.utils.AutenticadorWeb;
import br.ueg.evolution.utils.ObjectUtils;
import br.ueg.evolution.utils.Retorno;

public class MoradorVisao extends VisaoGenerica<Morador, MoradorControle> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private TextField cpf;
	private TextField nome;
	private TextField email;
	private TextField endereco;
	private TextField telefone;
	private Button 	addTelefone;
	private Grid<Telefone> gridTelefones;
	
	private List<Telefone> telefones;
	private List<Telefone> telefonesEx; // Telefones q serao excluidos.

	private GestorCondominio gestor;
	
	public MoradorVisao(MenuVisao menu) {
		super(menu);
		gestor =  (GestorCondominio) AutenticadorWeb.getInstancia().getPessoa("usuario").getModelo();
	}

	@Override
	protected Grid<Morador> getGrid() {
		Grid<Morador> grid = new Grid<>();
		grid.addColumn(Morador::getCpf_formatado).setCaption("CPF").setWidth(150);
		grid.addColumn(Morador::getNome).setCaption("Nome");
		grid.addColumn(p -> p.getAtivo() ? "Ativo" : "Inativo").setCaption("Situação");
		return grid;
	}

	@Override
	public void ativar() {

		modelo.setAtivo(true);
		Retorno<Morador> ret =  controle.alterar(modelo);
		if(ret.isOk()){
			ret.setMensagem( nomeModelo + " ativado com sucesso");
			editar();
		}
		notificar(ret);
	}

	@Override
	protected boolean persistido() {
		return  !ObjectUtils.isNullOrEmpty(modelo.getId_pessoa());
	}

	@Override
	protected void adicionarCampos() {
		HorizontalLayout linha = new HorizontalLayout();
		
		VerticalLayout campos = new VerticalLayout();
		HorizontalLayout linha01 = new HorizontalLayout();
		cpf  = instanciarTextField("CPF", true, 14);
		InputMask mascaraCPF = new InputMask("999.999.999-99");
		mascaraCPF.extend(cpf);
		mascaraCPF.setClearIncomplete(true);
		
		nome = instanciarTextField("Nome", true, 40);
		linha01.addComponents(cpf, nome);
		
		HorizontalLayout linha02 = new HorizontalLayout();
		email    = instanciarTextField("E-mail", true, 30);
		endereco = instanciarTextField("Endereço", true, 80);
		linha02.addComponents(email, endereco);
		campos.addComponents(linha01, linha02);
		
		VerticalLayout telefoneLayout = new VerticalLayout();
		HorizontalLayout linhat01 = new HorizontalLayout();
		telefone = instanciarTextField("Telefone", false, 11);
		InputMask mascaraTelefone = new InputMask("(99) 99999-9999");
		mascaraTelefone.extend(telefone);
		//mascaraTelefone.
		addTelefone = instanciarButton("", "primary");
		addTelefone.setIcon(VaadinIcons.PLUS);
		addTelefone.addStyleName("add-telefone");
		linhat01.addComponents(telefone, addTelefone);
		
		HorizontalLayout linhat02 = new HorizontalLayout();
		
		gridTelefones = new Grid<>();
		gridTelefones.addColumn(Telefone::getNumero_formatado).setCaption("Telefone");
		gridTelefones.setHeight("230px");
		gridTelefones.addColumn(e -> {return "Remover";},
		      new ButtonRenderer<>(clickEvent -> {
		    	  telefones.remove(clickEvent.getItem());
		    	  telefonesEx.add(clickEvent.getItem());
		          gridTelefones.setItems(telefones);
		    })).setMaximumWidth(150).setSortable(false);
		
		if(! ObjectUtils.isNullOrEmpty(modelo.getTelefones())) {
			telefones  = modelo.getTelefones();	
		}else {
			telefones = new ArrayList<>();	
		}
		telefonesEx = new ArrayList<>(); 
		gridTelefones.setItems(telefones);
		linhat02.addComponent(gridTelefones);
		telefoneLayout.addComponents(linhat01, linhat02);
		
		linha.addComponents(campos, telefoneLayout);
		form.addComponents(linha);
	}

	@Override
	protected void configurarBinder() {

		binder.forField(cpf).asRequired("").bind("cpf");
		binder.forField(nome).asRequired("").bind("nome");
		
		binder.forField(endereco).asRequired("").bind("endereco");
		binder.forField(email).asRequired("").bind("email");
	}
	
	@Override
	protected void setEventosForm() {
		super.setEventosForm();
		addTelefone.addClickListener(e -> {
			if(ObjectUtils.isNullOrEmpty(telefone.getValue())) {
				retorno = new Retorno<Morador>(false);
				retorno.setMensagem("Informe o número do morador");
				notificar(retorno);
			}else {
				Telefone VOtelefone = new Telefone();
				VOtelefone.setNumero(telefone.getValue());
				VOtelefone.setMorador(modelo);
				telefones.add(0, VOtelefone);
				gridTelefones.setItems(telefones);	
				
				telefone.clear();
			}
		});
	}
	
	@Override
	public void inserir() {

		if(ObjectUtils.isNullOrEmpty(telefones)) {
			notificar(new Retorno<>(false, "Informe pelo menos um telefone."));
		}else {
			Retorno<Morador> ret = null;
			if(!binder.validate().isOk()){
				ret = new Retorno<>(false);
				ret.setMensagem("Preencha os campos em destaque");
			}else{
				modelo.setGestor(gestor);
				modelo.setPrimeiro_acesso(true);
				modelo.setSenha("!@*&$¨R$W#25");

				ret = controle.inserir(modelo);
				if(ret.isOk()){
					
					TelefoneControle controleTelefone = new TelefoneControle();
					controleTelefone.adicionarTelefones(telefones);
					
					lista.add(modelo);
					atualizarGrid();
					setConteudo(telaListagem);

				}
			}
			notificar(ret);
		}
	}
	
	@Override
	public void editar() {
		super.editar();
		boolean edit = habilitarEdicao.getValue();
		if(persistido()) {
			cpf.setReadOnly(true);
			telefones = modelo.getTelefones();
			
			gravar.setVisible(modelo.getAtivo());
			ativar.setVisible(!modelo.getAtivo());
			excluir.setVisible(modelo.getAtivo());
			habilitarEdicao.setReadOnly(!modelo.getAtivo());
		}else {
			cpf.setReadOnly(false);
			telefones = new ArrayList<>();// Remover linha
			gravar.setVisible(true);
			ativar.setVisible(false);
			excluir.setVisible(false);
		}
		
		if(edit) {
			telefone.setReadOnly( false);
			addTelefone.setEnabled( true);
			gridTelefones.setEnabled(true);
		}else {
			telefone.setReadOnly( true);
			addTelefone.setEnabled( false);
			gridTelefones.setEnabled(false);
		}
		telefonesEx = new ArrayList<>();
		gridTelefones.setItems(telefones);
	}
	
	@Override
	public void alterar() {
		if(ObjectUtils.isNullOrEmpty(telefones)) {
			notificar(new Retorno<>(false, "Informe pelo menos um telefone."));
			return;
		}
		
		Retorno<Telefone> ret = new Retorno<>(true);
		if( ! ObjectUtils.isNullOrEmpty(telefonesEx)) {
			TelefoneControle controleTelefone = new TelefoneControle();
			ret = controleTelefone.excluirTelefones(telefonesEx);
		}
		if(! ObjectUtils.isNullOrEmpty(telefones)) {
			TelefoneControle controleTelefone = new TelefoneControle();
			ret = controleTelefone.adicionarTelefones(telefones);
		}
		
		if(ret.isOk()) {
			super.alterar();	
		}else {
			Retorno<Morador> ret2 = new Retorno<>(ret.isOk());
			ret2.setMensagem(ret.getMensagem());
			notificar(ret2); 
		}
	}

	@Override
	public void excluir() {
		
		retorno = controle.verificarIntegridadeRelacional(modelo);
		if(retorno.isOk()) {
			System.out.println("Apagando os dados dos telefones.");
			TelefoneControle controleTelefone = new TelefoneControle();
			controleTelefone.excluirTelefones(controle.listar(modelo).getLista().get(0).getTelefones());
		}

		retorno = controle.excluir(modelo);
		if(retorno.isOk()) {
			lista.remove(modelo);
			atualizarGrid();
			setConteudo(telaListagem);
		}
		notificar(retorno);	
	}

	@Override
	protected boolean ativo(Morador modelo) {
		// TODO Auto-generated method stub
		return modelo.getAtivo();
	}
}
