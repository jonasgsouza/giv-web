
package br.ueg.evolution.modelo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import br.ueg.evolution.utils.ObjectUtils;

@Entity
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Telefone {

	@Id
	@GeneratedValue
	@Column(length= 3, nullable = false)
	private Integer id_telefone;
	
	@Column(length = 11, nullable = false)
	private String numero;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "id_pessoa")
	@XmlTransient
	private Morador morador;

	public Integer getId_telefone() {
		return id_telefone;
	}

	public void setId_telefone(Integer id_telefone) {
		this.id_telefone = id_telefone;
	}

	/*public String getId_pessoa() {
		return id_pessoa;
	}

	public void setId_pessoa(String id_pessoa) {
		this.id_pessoa = id_pessoa;
	}*/
	
	public String getNumero() {
		return numero;
	}
	
	public String getNumero_formatado() {
		String new_numero = numero;
		System.out.println(numero);
		if(!ObjectUtils.isNullOrEmpty(new_numero)) {
			switch (new_numero.length()) {
			case 8:
				return new_numero.substring(0, 4) + "-" + new_numero.substring(4, 8); 
			case 9:
				return new_numero.substring(0, 5) + "-" + new_numero.substring(5, 9); 
			case 10:
				return "(" + new_numero.substring(0, 2) + ") " + new_numero.substring(2, 6) + "-" + new_numero.substring(6, 10); 
			case 11:
				return "(" + new_numero.substring(0, 2) + ") " + new_numero.substring(2, 7) + "-" + new_numero.substring(7, 11); 

			default:
				break;
			}
		}
		return new_numero;
	}
	public void setNumero(String numero) {
		if(!ObjectUtils.isNullOrEmpty(numero)) {
			numero = numero.replace("(", "");
			numero = numero.replace(")", "");
			numero = numero.replace(" ", "");
			numero = numero.replace("-", "");
			numero = numero.replaceAll("_", "");
		}
		
		this.numero = numero;
	}

	public Morador getMorador() {
		return morador;
	}

	public void setMorador(Morador morador) {
		this.morador = morador;
	}
}
