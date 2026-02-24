package br.ueg.evolution.modelo;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSchemaType;

@Entity
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Visita {
	
	@Id
	@GeneratedValue
	@Column(name = "id_visita", length= 3, nullable = false)
	private Integer id;
	
	@Column(name = "data_hora_inicial_prevista")
	@XmlSchemaType(name = "date")
	private Date dataInicialPrevista;
	
	@Column(name = "data_hora_final_prevista")
	@XmlSchemaType(name = "date")
	private Date dataFinalPrevista;
	
	@Column(name = "placa_carro", nullable = true, length = 7)
	private String placaCarro;
	
	@Column(nullable = true, length = 20)
	private String modelo;
	
	@JoinColumn(name = "id_visitante", nullable = false)
	@ManyToOne(optional = false)
	private Visitante visitante;
	
	@JoinColumn(name = "id_morador", nullable = false)
	@ManyToOne(optional = false)
	private Morador morador;
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Date getDataInicialPrevista() {
		return dataInicialPrevista;
	}

	public String getDataInicialPrevista_string(){

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		return dateFormat.format(dataInicialPrevista);
	}
	
	public void setDataInicialPrevista(Date dataInicialPrevista) {
		this.dataInicialPrevista = dataInicialPrevista;
	}

	public Date getDataFinalPrevista() {
		return dataFinalPrevista;
	}
	
	public String getDataFinalPrevista_string(){

		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		return dateFormat.format(dataFinalPrevista);
	}
	
	public void setDataFinalPrevista(Date dataFinalPrevista) {
		this.dataFinalPrevista = dataFinalPrevista;
	}

	public String getPlacaCarro() {
		return placaCarro;
	}

	public void setPlacaCarro(String placaCarro) {
		this.placaCarro = placaCarro;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Visitante getVisitante() {
		return visitante;
	}

	public void setVisitante(Visitante visitante) {
		this.visitante = visitante;
	}

	public Morador getMorador() {
		return morador;
	}

	public void setMorador(Morador morador) {
		this.morador = morador;
	}
}
