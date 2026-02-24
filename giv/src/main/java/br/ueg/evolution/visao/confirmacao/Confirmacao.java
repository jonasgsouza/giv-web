package br.ueg.evolution.visao.confirmacao;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import com.vaadin.ui.Button;
import com.vaadin.ui.HorizontalLayout;
import com.vaadin.ui.Label;
import com.vaadin.ui.Layout;
import com.vaadin.ui.VerticalLayout;
import com.vaadin.ui.Window;

import br.ueg.evolution.utils.Retorno;
import br.ueg.evolution.visao.MenuVisao;
import br.ueg.evolution.visao.VisaoGenerica;

public class Confirmacao extends VerticalLayout{
	/**
	 * 
	 */
	private static final long serialVersionUID = 2363235136898936910L;
	private MenuVisao menu;
	private Window janela; 
	private Button sim;
	private Button nao;
	private Label label;
	private String texto;
	private String acao;
	private VisaoGenerica<?,?> tela;
	
	private Layout conteudo;
	
	public Confirmacao(String texto, String acao, VisaoGenerica<?,?> tela) {
		this.menu = tela.getMenu();
		this.texto = texto;
		this.acao = acao;
		this.tela = tela;
		criarConfirmacao();
		eventos();
		configurarJanela();
	}

	public Confirmacao(Layout conteudo, String acao, VisaoGenerica<?,?> tela) {
		this.menu = tela.getMenu();
		this.acao = acao;
		this.tela = tela;
		this.conteudo = conteudo;
		criarConfirmacao();
		eventos();
		configurarJanela();
	}
	
	private void criarConfirmacao() {
		

		sim = new Button();
		nao = new Button();
		sim.setCaption("Sim");
		nao.setCaption("Não");
		sim.addStyleName("primary small");
		nao.addStyleName("danger small");
		sim.setWidth("125px");
		nao.setWidth("125px");
		
		if(conteudo != null) {
			//setWidth("500px");
			//setHeight("330px");

			HorizontalLayout layoutHorizontal = new HorizontalLayout();
			layoutHorizontal.setSizeFull();
			layoutHorizontal.addComponents(sim, nao);
			addComponent(new VerticalLayout(conteudo, layoutHorizontal));
		}else {
			setWidth("300px");
			setHeight("130px");
			label = new Label();
			label.setValue(texto);
			label.setStyleName("middle");
			addComponent(label);

			HorizontalLayout layoutHorizontal = new HorizontalLayout();
			layoutHorizontal.setSizeFull();
			layoutHorizontal.addComponents(sim, nao);
			addComponent(layoutHorizontal);
		}
	}
	
	private void eventos() {
		sim.addClickListener(e ->{
			try {
				Method m = tela.getClass().getMethod(acao, new Class[]{});
				Object retorno = m.invoke(tela, new Object[]{});
				System.out.println(retorno);
				if(retorno == null) {
					janela.close();	
				}else {
					if(retorno instanceof Boolean) {
						if((boolean) retorno) {
							janela.close();		
						}
					}
				}
				
			}catch( SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException ex2) {
				ex2.printStackTrace();
				tela.notificar(new Retorno<>(false, ex2.getMessage()));
			}
		});
		nao.addClickListener(e ->{
			janela.close();
		});
	}

	public void exibir(){
		menu.getUI().addWindow(janela);
	}

	private void configurarJanela(){
		janela = new Window();
		janela.setContent(this);
		janela.setResizable(false);
		janela.setModal(true);
		janela.setClosable(true);
		janela.setDraggable(false);
	}

}
