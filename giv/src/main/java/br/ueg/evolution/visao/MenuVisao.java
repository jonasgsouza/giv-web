package br.ueg.evolution.visao;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import com.vaadin.icons.VaadinIcons;
import com.vaadin.server.ThemeResource;
import com.vaadin.ui.Button;
import com.vaadin.ui.Component;
import com.vaadin.ui.Image;
import com.vaadin.ui.Layout;
import com.vaadin.ui.TabSheet;
import com.vaadin.ui.TabSheet.SelectedTabChangeEvent;
import com.vaadin.ui.VerticalLayout;

import br.ueg.evolution.utils.AutenticadorWeb;

@SuppressWarnings("serial")
public class MenuVisao extends VerticalLayout {
	private TabSheet tabsheet;

	protected Layout conteudo = null;
	public MenuVisao() {
		super();

		if(conteudo == null) {
			this.setMargin(false);
			conteudo = new VerticalLayout();
		}		
		conteudo.setId("conteudo");
		conteudo.setSizeFull();
		//		corpoPrincipal.addStyleName("content padding-right padding-bottom padding-left content-section padding");
		this.removeAllComponents();
		this.addComponent(getMenuInicial());
		
		controlarPermissoes();
	}

	public Component getMenuInicial() {
		final VerticalLayout layout = new VerticalLayout();
		Component lay_image = new Image(null, new ThemeResource("House Logo fundo transparente.png"));
		lay_image.setWidth("100px");
		lay_image.setHeight("120px");
		lay_image.addStyleName("giv-logo");
		layout.addComponents(getMenuBar(), conteudo,lay_image);
		return layout;
	}

	private Component getMenuBar() {
		tabsheet = new TabSheet();
		tabsheet.addTab(new VerticalLayout(), "Inicio", 	VaadinIcons.HOME);
		tabsheet.addTab(new VerticalLayout(), "Porteiros");
		tabsheet.addTab(new VerticalLayout(), "Moradores");		

		tabsheet.addTab(new VerticalLayout(), "Controlar Visita");		
		tabsheet.addTab(new Button(), "Sair", 		VaadinIcons.SIGN_OUT);
		tabsheet.addSelectedTabChangeListener(new TabSheet.SelectedTabChangeListener() {
			public void selectedTabChange(SelectedTabChangeEvent event) {
				try {
					// Find the tabsheet
					TabSheet tabsheet = event.getTabSheet();
					// Find the tab (here we know it's a layout)
					if(tabsheet.getSelectedTab() instanceof Button){
						sair();
					}else{
						Layout tab = (Layout) tabsheet.getSelectedTab();
						// Get the tab caption from the tab object
						String caption = tabsheet.getTab(tab).getCaption();
						System.out.println(caption);
						Method method = MenuVisao.this.getClass().getMethod(caption.toLowerCase().replace(" ", "_"));
						method.invoke(MenuVisao.this);
					}
				} catch (NoSuchMethodException | SecurityException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
					e.printStackTrace();
				}
			}
		});
		Component lay_image = new Image(null, new ThemeResource("House Logo fundo transparente.png"));
		lay_image.setWidth("100px");
		lay_image.setHeight("120px");
		lay_image.addStyleName("pull-right");
		inicio(); //REmover codigo
		tabsheet.addStyleName("pull-right");
		return tabsheet;
	}
	
	public void controlarPermissoes(){
		String tipo  = AutenticadorWeb.getInstancia().getPessoa("usuario").getModelo().getTipo();
		
		boolean gestor = tipo.equals("G");
		tabsheet.getTab(1).setVisible(gestor);
		tabsheet.getTab(2).setVisible(gestor);
		
		boolean porteiro = tipo.equals("P");
		tabsheet.getTab(3).setVisible(porteiro);
	}
	
	public void inicio() {
		setConteudoCentral(new VerticalLayout());
	}

	public void porteiros() {
		setConteudoCentral(new PorteiroVisao(MenuVisao.this));
	}

	public void sair() {
		AutenticadorWeb.getInstancia().finalizarSessao("usuario");;
		getUI().setContent(new LoginVisao());
	}

	public void moradores() {
		setConteudoCentral(new MoradorVisao(MenuVisao.this));
	}
	
	public void controlar_visita() {
		setConteudoCentral(new ControleVisao(MenuVisao.this));
	}
	public void setConteudoCentral(Component component) {
		conteudo.removeAllComponents();
		conteudo.addComponent(component);
	}

	public Layout getConteudo() {
		return conteudo;
	}

	public void setConteudo(Layout conteudo) {
		this.conteudo = conteudo;
	}
}
