package givwebservice.br.ueg.evolution.utils;

import java.util.Date;

import br.ueg.evolution.modelo.Morador;

public class SessaoMobile {
	
	private String hash;
	private Date tempo;
	private Morador morador;
	
	public Date getTempo() {
		return tempo;
	}
	public void setTempo(Date tempo) {
		this.tempo = tempo;
	}
	public Morador getMorador() {
		return morador;
	}
	public void setMorador(Morador morador) {
		this.morador = morador;
	}
	public String getHash() {
		return hash;
	}
	public void setHash(String hash) {
		this.hash = hash;
	}

}
