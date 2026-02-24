package br.ueg.evolution.modelo;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;

import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

@Entity
public class Morador extends Pessoa{
	public Morador(){
		setTipo("M");
		setAtivo(true);
	}
	
	@Column(length = 11, nullable = false)
	private String cpf;
	
	@Column(length = 40, nullable = false)
	private String nome;
	
	@Column(length = 30, nullable = false)
	private String email;
	
	@Column(length = 80, nullable = false)
	private String endereco;
	
	@Column(nullable = false)
	private Boolean primeiro_acesso;	
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "id_gestor_condominio")
	private GestorCondominio gestor;

	@OneToMany(mappedBy = "morador", fetch = FetchType.EAGER)
	private List<Telefone> telefones;
	
	@OneToMany(mappedBy = "morador", fetch = FetchType.LAZY)
	@LazyCollection(LazyCollectionOption.FALSE)
	private List<Visitante> visitantes;
	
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

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public Boolean getPrimeiro_acesso() {
		return primeiro_acesso;
	}

	public void setPrimeiro_acesso(Boolean primeiro_acesso) {
		this.primeiro_acesso = primeiro_acesso;
	}

	public GestorCondominio getGestor() {
		return gestor;
	}

	public void setGestor(GestorCondominio gestor) {
		this.gestor = gestor;
	}

	public List<Telefone> getTelefones() {
		return telefones;
	}

	public void setTelefones(List<Telefone> telefones) {
		this.telefones = telefones;
	}

	public List<Visitante> getVisitantes() {
		return visitantes;
	}

	public void setVisitantes(List<Visitante> visitantes) {
		this.visitantes = visitantes;
	}
	
	
}
