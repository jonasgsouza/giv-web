package br.ueg.evolution.utils;

import java.lang.reflect.Field;
import java.util.List;

import org.hibernate.FlushMode;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class HibernateUtils {
	private static HibernateUtils instancia;
	private Session sessao;
	private SessionFactory fabricaSessao;

	private HibernateUtils(){
		fabricaSessao = 
				new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	}

	public static HibernateUtils getInstancia(){
		if(instancia == null){
			instancia = new HibernateUtils();
		}
		return instancia;
	}

	public void abrirSessao(){
		if(!sessaoAberta()){
			sessao = fabricaSessao.openSession();
			sessao.setHibernateFlushMode(FlushMode.MANUAL);
		}
	}

	public void fecharSessao(){
		if(sessaoAberta()){
			sessao.close();
			sessao = null;
		}
	}

	public boolean sessaoAberta(){
		return sessao != null && sessao.isOpen();
	}

	public void iniciarTransacao(){
		abrirSessao();
		sessao.beginTransaction();
	}

	public void cancelarTransacao(){
		if(sessaoAberta()){
			sessao.getTransaction().rollback();
		}
	}

	public void finalizarTransacao(){
		if(sessaoAberta()){
			sessao.flush();
			sessao.getTransaction().commit();
			fecharSessao();
		}
	}

	public Session getSessao() {
		return sessao;
	}

	public void setSessao(Session sessao) {
		this.sessao = sessao;
	}

	public Object inicializar(Object entidade, Object proxy, Integer id){
		try{
			iniciarTransacao();
			Field[] atributos = entidade.getClass().getDeclaredFields();
			String coluna = "";
//			String colunaId = "";
			for(Field atributo : atributos){
				if(atributo.getType().isAssignableFrom(List.class)){
					coluna = atributo.getName();
				}
				//				if(atributo.getAnnotation(Id.class) != null){
				//					colunaId = atributo.getName();
				//					atributo.setAccessible(true);
				//					id = atributo.getLong(entidade);
				//					atributo.setAccessible(false);
				//				}
			}
			//			System.out.println("select " + coluna + " from " + entidade.getClass().getSimpleName()
			//					+ " where id_pessoa = " + id);
			Object ret =  sessao.createQuery("select " + coluna + " from " + entidade.getClass().getSimpleName()
										+ " where " + entidade.getClass().getSimpleName() 
											+ ".id_pessoa = " + id).list();
			finalizarTransacao();
			return ret;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}

}
