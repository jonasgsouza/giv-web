package br.ueg.evolution.modelo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Porteiro extends Pessoa {
	
	public Porteiro(){
		setTipo("P");
		setAtivo(true);
	}

	@Column(length = 11, nullable = false)
	private String cpf;
	
	@Column(length = 40, nullable = false)
	private String nome;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "id_gestor_condominio")
	private GestorCondominio gestor;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCpf() {
		return cpf;
	}
	public String getCpf_formatado() {
		if(cpf == null || cpf.length() != 11) return cpf;
		return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-" + cpf.substring(9, 11);
	}
	public void setCpf(String cpf) {
		if(cpf != null) {
			cpf = cpf.replace(".", "");
			cpf = cpf.replace(".", "");
			cpf = cpf.replace("-", "");
		}
		this.cpf = cpf;
		setUsuario(cpf);
	}
	public GestorCondominio getGestor() {
		return gestor;
	}
	public void setGestor(GestorCondominio gestor) {
		this.gestor = gestor;
	}
}
