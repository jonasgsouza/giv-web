package br.ueg.evolution.visao;

import javax.servlet.annotation.WebServlet;

import com.vaadin.annotations.Theme;
import com.vaadin.annotations.Title;
import com.vaadin.annotations.VaadinServletConfiguration;
import com.vaadin.server.VaadinRequest;
import com.vaadin.server.VaadinServlet;
import com.vaadin.server.VaadinSession;
import com.vaadin.ui.UI;

@Theme("mytheme")
@Title(value = "GIV - Gestão informatizada de visitas")
public class GivUI extends UI {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void init(VaadinRequest request) {
		if(VaadinSession.getCurrent().getAttribute("usuario") == null){
			setContent(new LoginVisao());
		}else{
			setContent(new MenuVisao());
		}
	}


	@WebServlet(urlPatterns = "/*", name = "GivUIServlet", asyncSupported = true)
	@VaadinServletConfiguration(ui = GivUI.class, productionMode = true)
	public static class GivUIServlet extends VaadinServlet{

		/**
		 * 
		 */
		private static final long serialVersionUID = 1L;

	}
}
