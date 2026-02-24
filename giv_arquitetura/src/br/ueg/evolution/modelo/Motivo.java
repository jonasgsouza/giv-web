package br.ueg.evolution.modelo;

import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Motivo {
	
	public Motivo() {
	
	}
	
	public Motivo(Integer id_motivo, String descricao){
		this.id_motivo = id_motivo;
		this.descricao = descricao;
		
	}
	@Id
	@GeneratedValue
	@Column(nullable = false)
	private Integer id_motivo;

	@Column(nullable = false)
	private String descricao;

	public Integer getId_motivo() {
		return id_motivo;
	}

	public void setId_motivo(Integer id_motivo) {
		this.id_motivo = id_motivo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
}
