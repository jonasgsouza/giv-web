package br.ueg.evolution.dao.generico;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;

import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import org.hibernate.Session;

import br.ueg.evolution.utils.HibernateUtils;
import br.ueg.evolution.utils.Retorno;

public abstract class DAOGenerico<M> {
	Class<M> classeModelo;

	@SuppressWarnings("unchecked")
	public DAOGenerico(){
		classeModelo = ((Class<M>) ((ParameterizedType) 
				(getClass().getGenericSuperclass())).getActualTypeArguments()[0]);
	}

	protected Session getSessao(){
		return HibernateUtils.getInstancia().getSessao();
	}


	public Retorno<M> inserir(M modelo){
		try{
			//			Retorno<M> ret = persistirObjetos();
			//			if(ret.isOk()){
			iniciarTransacao();
			getSessao().save(modelo);
			finalizarTransacao();
			return new Retorno<M>(true, classeModelo.getSimpleName() + " cadastrado com sucesso");
			//			}
			//			return ret;
		}catch(Exception e){
			cancelarTransacao();
			return new Retorno<M>(false,"Falha ao cadastrar");
		}
	}

	public Retorno<M> excluir(M modelo){
		try{
			iniciarTransacao();
			getSessao().delete(modelo);
			finalizarTransacao();
			return new Retorno<M>(true, classeModelo.getSimpleName() + " excluído com sucesso");
		}catch(Exception e){
			e.printStackTrace();
			cancelarTransacao();
			return new Retorno<M>(false,"Falha ao excluir");
		}
	}

	public Retorno<M> alterar(M modelo){
		try{
			iniciarTransacao();
			getSessao().update(modelo);
			finalizarTransacao();
			return new Retorno<M>(true, classeModelo.getSimpleName() + " alterado com sucesso");
		}catch(Exception e){
			e.printStackTrace();
			cancelarTransacao();
			return new Retorno<M>(false,"Falha ao alterar");
		}
	}

	@SuppressWarnings("unchecked")
	public Retorno<M> listar(M modelo){
		Retorno<M> ret = new Retorno<M>(true);
		try{
			if(modelo == null){
				iniciarTransacao();
				ret.setLista(getSessao().createQuery("from " + classeModelo.getSimpleName()).list());
				finalizarTransacao();
				return ret;
			}else{
				Class<?> superClasse = classeModelo;
				StringBuilder condicoes = new StringBuilder();
				StringBuilder consulta = new StringBuilder();
				consulta.append("from " + classeModelo.getSimpleName());
				while(superClasse != null && !superClasse.getSimpleName().equals("Object")){
					Field[] atributos = superClasse.getDeclaredFields();
					for(Field atributo : atributos){
						if(atributo.getAnnotation(ManyToMany.class) != null 
								|| atributo.getAnnotation(OneToOne.class) != null 
								|| atributo.getAnnotation(OneToMany.class) != null 
								|| atributo.getAnnotation(ManyToOne.class) != null) continue;
						String nomeAtributo = atributo.getName().substring(0,1).toUpperCase() + atributo.getName().substring(1);
						String nomeMetodo = "get" + nomeAtributo;
						Method getAtributo = superClasse.getDeclaredMethod(nomeMetodo, new Class<?>[0]);
						Object valor = getAtributo.invoke(modelo, new Object[0]);
						if(valor == null) continue;
						condicoes.append(" and " + atributo.getName() + " = '" + valor + "'");
					}
					superClasse = superClasse.getSuperclass();
				}
				if(condicoes.length() > 0){
					consulta.append(" where ");
					consulta.append(condicoes.substring(5));
				}
				iniciarTransacao();
				System.out.println(consulta);
				ret.setLista(getSessao().createQuery(consulta.toString()).list());
				finalizarTransacao();
			}
		}catch(IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException e){
			cancelarTransacao();
			ret.setOk(false);
			ret.setMensagem(e.getMessage());
		}
		return ret;
	}

	//	protected abstract Retorno<M> persistirObjetos();

	protected void iniciarTransacao(){
		HibernateUtils.getInstancia().iniciarTransacao();
	}

	protected void cancelarTransacao(){
		HibernateUtils.getInstancia().cancelarTransacao();
	}

	protected void finalizarTransacao(){
		HibernateUtils.getInstancia().finalizarTransacao();
	}

	@SuppressWarnings("unchecked")
	public Retorno<M> buscarPorCPF(String cpf) {
		Retorno<M> ret = new Retorno<>(true);
		try{
			iniciarTransacao();
			ret.setLista(getSessao().createQuery("from Pessoa where usuario = '" + cpf + "'").list());
			finalizarTransacao();
		}catch(Exception e){
			e.printStackTrace();
			cancelarTransacao();
			ret.setOk(false);
			ret.setMensagem(e.getMessage());
		}
		return ret;	
	}
	//	public void limparSessao(){
	//		getSessao().clear();
	//	}

}
