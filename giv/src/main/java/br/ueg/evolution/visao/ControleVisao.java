package br.ueg.evolution.visao;

import java.io.File;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import com.vaadin.event.ShortcutAction;
import com.vaadin.event.ShortcutListener;
import com.vaadin.icons.VaadinIcons;
import com.vaadin.server.FileResource;
import com.vaadin.server.Resource;
import com.vaadin.ui.AbstractOrderedLayout;
import com.vaadin.ui.Button;
import com.vaadin.ui.ComboBox;
import com.vaadin.ui.Grid;
import com.vaadin.ui.HorizontalLayout;
import com.vaadin.ui.IconGenerator;
import com.vaadin.ui.Image;
import com.vaadin.ui.Label;
import com.vaadin.ui.Layout;
import com.vaadin.ui.TextArea;
import com.vaadin.ui.TextField;
import com.vaadin.ui.VerticalLayout;

import br.ueg.evolution.controle.ControleControle;
import br.ueg.evolution.controle.MotivoControle;
import br.ueg.evolution.modelo.Controle;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.modelo.Motivo;
import br.ueg.evolution.modelo.Porteiro;
import br.ueg.evolution.modelo.Telefone;
import br.ueg.evolution.modelo.Visita;
import br.ueg.evolution.modelo.Visitante;
import br.ueg.evolution.utils.AutenticadorWeb;
import br.ueg.evolution.utils.ObjectUtils;
import br.ueg.evolution.utils.Retorno;
import br.ueg.evolution.visao.confirmacao.Confirmacao;

public class ControleVisao extends VisaoGenerica<Controle, ControleControle> {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private TextField txt_data_hora_chegada;
	private TextField txt_data_hora_saida;
	private TextArea  txt_motivo;

	private Button btn_autorizar;
	private Button btn_bloquear;

	private TextField vis_qrcode;

	private ComboBox<Motivo> motivos;

	private MotivoControle ctrl_motivo;

	private Porteiro porteiro;
	private Visita visita;
	private Motivo  motivo_obj;

	public ControleVisao(MenuVisao menu) {
		super(menu);
		this.nomeModelo = "Controle de visita";
		this.porteiro =  (Porteiro) AutenticadorWeb.getInstancia().getPessoa("usuario").getModelo();
	}


	@Override
	protected Grid<Controle> getGrid() {
		Grid<Controle> grid = new Grid<>();
		return grid;
	}

	@Override
	protected void montarListagem() {
		telaListagem = new VerticalLayout();
		telaListagem.setSizeUndefined();
		telaListagem.setCaption("Controle de visita");
		telaListagem.addStyleName("my-form-template");

		((AbstractOrderedLayout) telaListagem).setMargin(false);
		vis_qrcode =  instanciarTextField("Código da visita", true);
		adicionar = new Button();
		adicionar.setCaption("Pesquisar");
		adicionar.setIcon(VaadinIcons.SEARCH);
		adicionar.addStyleName("primary btn-down");

		vis_qrcode.clear();
		vis_qrcode.focus();
		telaListagem.addComponent(new HorizontalLayout(vis_qrcode, adicionar));
		setEventosGrid();
	}

	private void pesquisarVisita() {

		form = null;
		if( ObjectUtils.isNullOrEmpty(vis_qrcode.getValue())) {
			notificar(new Retorno<>(false, "Informe o código da visita."));
			vis_qrcode.focus();
			return;
		}

		Integer id_visita = null;
		try {
			id_visita = Integer.parseInt(vis_qrcode.getValue());
		}catch (Exception e1) {
			notificar(new Retorno<>(false, "QR Code informado está inválido."));
			return;
		}

		visita = new Visita();
		visita.setId(id_visita);

		modelo = new Controle();
		modelo.setVisita(visita);

		retorno = controle.listar(modelo);

		if(retorno.isOk() && ! ObjectUtils.isNullOrEmpty(retorno.getLista())) {
			List<Controle> lista = retorno.getLista();

			modelo = lista.get(0);
			visita = modelo.getVisita();

			if(modelo.getMotivo() != null) {
				if(motivos != null)
					motivos.setValue(modelo.getMotivo());
			}
			if( ! ObjectUtils.isNullOrEmpty(modelo.getData_hora_chegada()) && ! ObjectUtils.isNullOrEmpty(modelo.getData_hora_saida())) {
				notificar(new Retorno<>(false, "QR Code informado já foi utilizado."));
			}else {

				if(!ObjectUtils.isNullOrEmpty(modelo.getMotivo()) && ObjectUtils.isNullOrEmpty(modelo.getData_hora_chegada())) {
					notificar(new Retorno<>(false, "Visita não autorizada."));			
				}else {
					notificar(new Retorno<>(true, "Pesquisado com sucesso."));
					exibirForm(modelo);	
				}
			}
		}else {

			Retorno<Visita> ret = controle.pesquisarVisita(visita);
			if(ret.isOk()) {

				List<Visita> lista = ret.getLista();
				if( ! ObjectUtils.isNullOrEmpty(lista)) {

					ret.setMensagem("Pesquisado com sucesso.");
					visita = lista.get(0);
				}else {
					ret.setOk(false);
					ret.setMensagem("Não foi encontrado nenhum agendamento de visita com este código.");
				}
			}

			notificar(new Retorno<>(ret.isOk(), ret.getMensagem()));

			if(ret.isOk()) {

				modelo = new Controle();
				modelo.setVisita(visita);
				exibirForm(modelo);
			}
		}
	
	}
	
	@SuppressWarnings("serial")
	@Override
	protected void setEventosGrid() {
		if(adicionar != null) {
			
			vis_qrcode.addShortcutListener(new ShortcutListener("Código da visita", ShortcutAction.KeyCode.ENTER, null) {
				
				@Override
				public void handleAction(Object sender, Object target) {
					pesquisarVisita();
				}
			});
			adicionar.addClickListener(e ->{
				pesquisarVisita();
			});	
		}
	}

	@Override
	public void ativar() {

		/*modelo.setAtivo(true);
		Retorno<Morador> ret =  controle.alterar(modelo);
		if(ret.isOk()){
			ret.setMensagem( nomeModelo + " ativado com sucesso");
			editar();
		}
		notificar(ret);*/
	}

	@Override
	protected boolean persistido() {
		return  !ObjectUtils.isNullOrEmpty(modelo.getData_hora_chegada());
	}

	@Override
	protected void montarForm() {
		form = new VerticalLayout();
		form.setCaption(nomeModelo);
		form.addStyleName("form-section");
		adicionarCampos();
		HorizontalLayout buttons = new HorizontalLayout();

		btn_autorizar 	= instanciarButton("Autorizar", "friendly");
		btn_bloquear 	= instanciarButton("Não Autorizar", "danger");

		if(persistido()) {
			btn_autorizar.setCaption("Registrar Saída");
			btn_bloquear.setVisible(false);
		}else {
			btn_bloquear.setVisible(true);
			btn_autorizar.setCaption("Autorizar");

		}
		cancelar = instanciarButton("Cancelar", null);


		buttons.addComponents(btn_autorizar, btn_bloquear, cancelar);
		form.addComponent(buttons);
		configurarBinder();
		try {
			binder.bindInstanceFields(this);
		}catch (Exception e) {
		}
		setEventosForm();
	}

	@Override
	protected void adicionarCampos() {

		if(visita == null) visita = new Visita();
		Morador morador = (visita.getMorador() == null) ? new Morador() : visita.getMorador();
		Visitante visitante = (visita.getVisitante() == null) ? new Visitante() : visita.getVisitante();

		Label mor_nome = new Label();
		mor_nome.setCaption("<strong>Nome:</strong>");
		mor_nome.setCaptionAsHtml(true);

		Label mor_nome_val = new Label();
		mor_nome_val.setCaption(morador.getNome());
		mor_nome_val.setCaptionAsHtml(true);

		HorizontalLayout mor_nome_layout = new HorizontalLayout(mor_nome, mor_nome_val);

		Label mor_cpf = new Label();
		mor_cpf.setCaption("<strong>CPF:</strong>");
		mor_cpf.setCaptionAsHtml(true);

		Label mor_cpf_val = new Label();
		mor_cpf_val.setCaption(morador.getCpf_formatado());
		mor_cpf_val.setCaptionAsHtml(true);


		HorizontalLayout mor_cpf_layout = new HorizontalLayout(mor_cpf, mor_cpf_val);

		Grid<Telefone> mor_telefones = new Grid<>();
		mor_telefones.addColumn(Telefone::getNumero_formatado).setCaption("Telefones");
		mor_telefones.setHeight("200px");
		mor_telefones.setWidth("200px");
		mor_telefones.setItems(morador.getTelefones());

		HorizontalLayout mor_linha = new HorizontalLayout(new VerticalLayout(mor_cpf_layout, mor_nome_layout), new VerticalLayout(mor_telefones));
		mor_linha.setCaption("<strong>Dados do Morador</strong>");
		mor_linha.setCaptionAsHtml(true);

		Label vis_nome = new Label();
		vis_nome.setCaption("<strong>Nome:</strong>");
		vis_nome.setCaptionAsHtml(true);		

		Label vis_nome_val = new Label();
		vis_nome_val.setCaption(visitante.getNome());
		vis_nome_val.setCaptionAsHtml(true);


		HorizontalLayout vis_nome_layout = new HorizontalLayout(vis_nome, vis_nome_val);

		Label vis_modelo = new Label();
		vis_modelo.setCaption("<strong>Modelo:</strong>");
		vis_modelo.setCaptionAsHtml(true);

		Label vis_modelo_val = new Label();
		vis_modelo_val.setCaption(visita.getModelo());
		vis_modelo_val.setCaptionAsHtml(true);

		HorizontalLayout vis_modelo_layout = new HorizontalLayout(vis_modelo, vis_modelo_val);

		Label vis_placa = new Label();
		vis_placa.setCaption("<strong>Placa:</strong>");
		vis_placa.setCaptionAsHtml(true);

		Label vis_placa_val = new Label();
		vis_placa_val.setCaption(visita.getPlacaCarro());
		vis_placa_val.setCaptionAsHtml(true);

		HorizontalLayout vis_placa_layout = new HorizontalLayout(vis_placa, vis_placa_val);
		// Image as a file resource
		FileResource resource = null;
		retorno = pesquisarFoto(visitante);
		if(retorno.isOk()) {
			resource = new FileResource(new File(visitante.getCaminho_foto()));
		}else {
			notificar(retorno);
		}	

		// Show the image in the application
		Image vis_foto = new Image(null, resource);	
		vis_foto.setHeight("310px");
		vis_foto.setWidth ("320px");

		HorizontalLayout vis_linha = new HorizontalLayout(new VerticalLayout(vis_nome_layout, vis_modelo_layout, vis_placa_layout), new VerticalLayout(vis_foto));
		vis_linha.setCaption("<strong>Dados do Visitante</strong>");
		vis_linha.setCaptionAsHtml(true);



		txt_data_hora_chegada 	= instanciarTextField("Horário de Entrada", false);
		txt_data_hora_chegada.setReadOnly(true);
		txt_data_hora_chegada.setIcon(VaadinIcons.CALENDAR);

		if(! persistido()) {
			Calendar calendar = Calendar.getInstance();
			java.util.Date currentDate = calendar.getTime();
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			txt_data_hora_chegada.setValue(dateFormat.format(currentDate));
		}else {
			txt_data_hora_chegada.setValue(modelo.getData_hora_chegada_string());
		}

		txt_data_hora_saida 	= instanciarTextField("Horário de Saída", false);
		txt_data_hora_saida.setVisible(persistido());
		txt_data_hora_saida.setReadOnly(true);


		if(persistido()) {
			if(ObjectUtils.isNullOrEmpty(modelo.getData_hora_saida())) {
				Calendar calendar = Calendar.getInstance();
				java.util.Date currentDate = calendar.getTime();
				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				txt_data_hora_saida.setValue(dateFormat.format(currentDate));		
			}else {
				txt_data_hora_saida.setValue(modelo.getData_hora_saida_string());
			}
		}


		Label vis_periodo = new Label();
		vis_periodo.setCaption("<strong>Previsão de Chegada:</strong>");
		vis_periodo.setCaptionAsHtml(true);		

		Label vis_periodo_inicial_val = new Label();
		vis_periodo_inicial_val.setCaption(visita.getDataInicialPrevista_string());
		vis_periodo_inicial_val.setCaptionAsHtml(true);

		Label vis_periodo_final_val = new Label();
		vis_periodo_final_val.setCaption(visita.getDataFinalPrevista_string());
		vis_periodo_final_val.setCaptionAsHtml(true);


		HorizontalLayout vis_periodo_layout = new HorizontalLayout(vis_periodo, vis_periodo_inicial_val, vis_periodo_final_val);

		
		HorizontalLayout con_linha = new HorizontalLayout(new HorizontalLayout(txt_data_hora_chegada, txt_data_hora_saida), new HorizontalLayout(vis_periodo_layout));
		con_linha.setCaption("<strong>Dados da Visita</strong>");
		con_linha.setCaptionAsHtml(true);

		form.addComponents(con_linha, new HorizontalLayout(mor_linha, vis_linha));
	}

	private boolean foraIntervalo() {
		if(visita != null && !persistido()) {
			Calendar calendar = Calendar.getInstance();
			java.util.Date atual = calendar.getTime();

			if(atual.before(visita.getDataInicialPrevista()) || atual.after(visita.getDataFinalPrevista())) {
				notificar(new Retorno<>(false, "O horário de chegada está fora do intervalo informado pelo morador."
						/*+ "<br/>O intervalo previsto é entre " + visita.getDataInicialPrevista() + " e " + visita.getDataFinalPrevista() + "."*/), 30000);
				return true;
			}
		}

		return false;
	}
	private Retorno<Controle> pesquisarFoto(Visitante visitante) {

		File file = new File(visitante.getCaminho_foto());
		if( ! file.exists()) {
			return new Retorno<>(false , "Não foi encontrada a foto deste visitante.");
		}

		return new Retorno<>(true);
	}

	private Layout getLayoutMotivo() {
		
		Retorno<Motivo> ret_mot =  new MotivoControle().listar(null);
		List<Motivo> lista = ret_mot.getLista();
		if(lista == null) {
			lista = new ArrayList<>();
		}
		
		lista.add(new Motivo(-1, "Adicionar outro motivo"));
		
		VerticalLayout layout = new VerticalLayout();
		motivos = new ComboBox<Motivo>("Motivo", lista);
		
		motivos.addSelectionListener(e -> {
			Motivo motivo = e.getValue();
			if(motivo != null && motivo.getId_motivo() == -1) {
				this.txt_motivo.setVisible(true);	
			}else{
				this.txt_motivo.setVisible(false);
				this.txt_motivo.setValue("");
			}
		});
		motivos.setVisible(true);
		motivos.setWidth("385px");
		motivos.setItemIconGenerator(new IconGenerator<Motivo>() {
			
			@Override
			public Resource apply(Motivo item) {
				if(item != null) {
					if(item.getId_motivo() == -1) {
						return VaadinIcons.PLUS;
					}
				}
				return null;
			}
		});
		motivos.setItemCaptionGenerator(e ->{
			return e.getDescricao();
		});
		
		txt_motivo = new TextArea("Motivo");
		txt_motivo.setMaxLength(200);
		txt_motivo.setWidth("385px");
		txt_motivo.setRequiredIndicatorVisible(true);
		txt_motivo.setVisible(false);
		
		layout.addComponents(motivos, txt_motivo);
		return layout;
	}
	
	@Override
	protected void configurarBinder() {

		//binder.forField(data_hora_chegada).bind("data_hora_chegada");
		//binder.forField(data_hora_saida).bind("data_hora_saida");
		//binder.forField(motivo).bind("motivo");
	}

	@Override
	protected void setEventosForm() {
		super.setEventosForm();

		btn_autorizar.addClickListener(e -> {

			if(persistido()) {
				try {
					DateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
					modelo.setData_hora_saida(format.parse(txt_data_hora_saida.getValue()));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
				
				super.alterar();
				
				return;
			}
			/*if(motivos.isVisible()) {
				Motivo motivo = motivos.getValue();
				if(motivo != null && !ObjectUtils.isNullOrEmpty(motivo.getId_motivo())) {
					Retorno<Motivo> ret = new Retorno<Motivo>(true);
					if(motivo.getId_motivo() == -1) {
						motivo.setId_motivo(null);
						motivo.setDescricao(txt_motivo.getValue());
						ctrl_motivo = new MotivoControle();
						ret = ctrl_motivo.inserir(motivo);
					}

					if( !ret.isOk()) {
						notificar(new Retorno<>(ret.isOk(), ret.getMensagem()));
						return;	
					}
				}
				modelo.setMotivo(motivo);	
			}*/

			modelo.setPorteiro(porteiro);
			modelo.setVisita(visita);
			try {
				DateFormat format = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				modelo.setData_hora_chegada(format.parse(txt_data_hora_chegada.getValue()));
			} catch (ParseException e1) {
				e1.printStackTrace();
			}
			super.inserir();	
		});

		btn_bloquear.addClickListener(e -> {
			
			Confirmacao confirmacao = new Confirmacao(getLayoutMotivo(), "bloquearVisita", this);
			
			confirmacao.exibir();
			/*motivo_obj = motivos.getValue();
			if(motivo_obj == null || ObjectUtils.isNullOrEmpty(motivo_obj.getId_motivo())) {
				notificar(new Retorno<>(false, "Informe o motivo do bloqueio."));
				motivos.focus();
			}else {

				if(motivo_obj.getId_motivo() == -1 && ObjectUtils.isNullOrEmpty(txt_motivo.getValue())) {
					notificar(new Retorno<>(false, "Informe a descrição do motivo do bloqueio."));
					txt_motivo.focus();
				}else {
					new Confirmacao("Deseja bloquear esta visita?", "bloquearVisita", this).exibir();
				}
			}*/
			
		});
	}

	
	public boolean bloquearVisita() {
		
		motivo_obj = motivos.getValue();
		if(motivo_obj == null || ObjectUtils.isNullOrEmpty(motivo_obj.getId_motivo())) {
			notificar(new Retorno<>(false, "Informe o motivo do bloqueio."));
			motivos.focus();
			
			return false;
		}else {

			if(motivo_obj.getId_motivo() == -1 && ObjectUtils.isNullOrEmpty(txt_motivo.getValue())) {
				notificar(new Retorno<>(false, "Informe a descrição do motivo do bloqueio."));
				txt_motivo.focus();

				return false;
			}
		}
		
		if(motivo_obj != null && !ObjectUtils.isNullOrEmpty(motivo_obj.getId_motivo())) {
			Retorno<Motivo> ret = new Retorno<Motivo>(true);
			if(motivo_obj.getId_motivo() == -1) {
				motivo_obj.setId_motivo(null);
				motivo_obj.setDescricao(txt_motivo.getValue());
				ctrl_motivo = new MotivoControle();
				ret = ctrl_motivo.inserir(motivo_obj);
			}

			if( !ret.isOk()) {
				notificar(new Retorno<>(ret.isOk(), ret.getMensagem()));
				return false;	
			}
		}


		modelo.setMotivo(motivo_obj);
		modelo.setPorteiro(porteiro);
		modelo.setVisita(visita);
		super.inserir();
		
		return true;
	}

	@Override
	protected boolean ativo(Controle modelo) {
		return true;
	}

}
