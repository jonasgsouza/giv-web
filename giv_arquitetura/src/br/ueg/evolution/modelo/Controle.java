package br.ueg.evolution.modelo;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class Controle implements Serializable{

	@Id
	@JoinColumn(name = "id_visita", nullable = false)
	@ManyToOne(optional = false)
	private Visita visita;

	@Id
	@JoinColumn(name = "id_porteiro", nullable = false)
	@ManyToOne(optional = false)
	private Porteiro porteiro;

	@Column(name = "data_hora_chegada",  nullable = true)
	private Date data_hora_chegada;

	@Column(name = "data_hora_saida",  nullable = true)
	private Date data_hora_saida;
	
	/*@Column(name = "status",  nullable = false, length = 1)
	private String status;*/ // Status da visita no sistema. Sendo 
	//"L" --> O visitante foi liberado, 
	//"B" --> O visitante teve a visita bloqueada e 
	//"C" --> O visitante concluiu a visita ao morador.

	@JoinColumn(name = "id_motivo", nullable = true)
	@ManyToOne(optional = true)
	private Motivo motivo;

	
	public Porteiro getPorteiro() {
		return porteiro;
	}

	public void setPorteiro(Porteiro porteiro) {
		this.porteiro = porteiro;
	}

	public Visita getVisita() {
		return visita;
	}

	public void setVisita(Visita visita) {
		this.visita = visita;
	}

	public Date getData_hora_chegada() {
		return data_hora_chegada;
	}

	public void setData_hora_chegada(Date data_hora_chegada) {
		this.data_hora_chegada = data_hora_chegada;
	}

	public Date getData_hora_saida() {
		return data_hora_saida;
	}

	public void setData_hora_saida(Date data_hora_saida) {
		this.data_hora_saida = data_hora_saida;
	}

	public Motivo getMotivo() {
		return motivo;
	}

	public void setMotivo(Motivo motivo) {
		this.motivo = motivo;
	}
	
	public String getData_hora_chegada_string(){

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		return dateFormat.format(data_hora_chegada);
	}	

	public String getData_hora_saida_string(){

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		return dateFormat.format(data_hora_saida);
	}

	
}