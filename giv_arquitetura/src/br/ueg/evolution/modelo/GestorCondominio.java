package br.ueg.evolution.modelo;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;


@Entity
public class GestorCondominio extends Pessoa {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3971066091667630295L;

	@Column(length = 40, nullable = false)
	private String nome;
	
	@Column(length = 30, nullable = false)
	private String email;
	
//	@OneToMany(mappedBy = "gestor", fetch = FetchType.LAZY)
//	private List<Porteiro> porteiros;
//	
//	@OneToMany(mappedBy = "gestor", fetch = FetchType.LAZY)
//	private List<Morador> moradores;
	
	public GestorCondominio() {
		setTipo("G");
	}
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

//	public List<Porteiro> getPorteiros() {
//		return porteiros;
//	}
//
//	public void setPorteiros(List<Porteiro> porteiros) {
//		this.porteiros = porteiros;
//	}
//
//	public List<Morador> getMoradores() {
//		return moradores;
//	}
//
//	public void setMoradores(List<Morador> moradores) {
//		this.moradores = moradores;
//	}

	
}
