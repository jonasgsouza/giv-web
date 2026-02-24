
package br.ueg.evolution.modelo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

@Entity
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Visitante {

	@Id
	@GeneratedValue
	@Column(length= 3, nullable = false)
	private Integer id_visitante;
	
	@Column(length = 40, nullable = false)
	private String nome;
	
	@Column(length = 40, nullable = false)
	private String caminho_foto;
	
	@Column(nullable = false)
	private boolean ativo;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "id_pessoa")
	@XmlTransient
	private Morador morador;

	@Transient
	private String imagem_base64;

	public Integer getId_visitante() {
		return id_visitante;
	}

	public void setId_visitante(Integer id_visitante) {
		this.id_visitante = id_visitante;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCaminho_foto() {
		return caminho_foto;
	}

	public void setCaminho_foto(String caminho_foto) {
		this.caminho_foto = caminho_foto;
	}

	public boolean isAtivo() {
		return ativo;
	}
	
	public boolean getAtivo() {
		return ativo;
	}
	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}

	public Morador getMorador() {
		return morador;
	}

	public void setMorador(Morador morador) {
		this.morador = morador;
	}

	public String getImagem_base64() {
		return imagem_base64;
	}

	public void setImagem_base64(String imagem_base64) {
		this.imagem_base64 = imagem_base64;
	}

	
}
