package br.ueg.evolution.utils;

import java.util.List;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Retorno<M> {

	private boolean ok;
	private String mensagem;
	private List<M> lista;
	private M modelo;
	
	public Retorno(){}

	public Retorno(boolean ok, String mensagem, List<M> lista, M modelo) {
		super();
		this.ok = ok;
		this.mensagem = mensagem;
		this.lista = lista;
		this.modelo = modelo;
	}


	public Retorno(boolean ok) {
		super();
		this.ok = ok;
	}


	public Retorno(boolean ok, String mensagem, List<M> lista) {
		super();
		this.ok = ok;
		this.mensagem = mensagem;
		this.lista = lista;
	}


	public Retorno(boolean ok, String mensagem, M modelo) {
		super();
		this.ok = ok;
		this.mensagem = mensagem;
		this.modelo = modelo;
	}


	public Retorno(boolean ok, String mensagem) {
		super();
		this.ok = ok;
		this.mensagem = mensagem;
	}


	public boolean isOk() {
		return ok;
	}
	public void setOk(boolean ok) {
		this.ok = ok;
	}
	public String getMensagem() {
		return mensagem;
	}
	public void setMensagem(String mensagem) {
		this.mensagem = mensagem;
	}
	public List<M> getLista() {
		return lista;
	}
	public void setLista(List<M> lista) {
		this.lista = lista;
	}
	public M getModelo() {
		return modelo;
	}
	public void setModelo(M modelo) {
		this.modelo = modelo;
	}

}
