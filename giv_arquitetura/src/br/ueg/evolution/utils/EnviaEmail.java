package br.ueg.evolution.utils;

import org.apache.commons.mail.EmailException;
import org.apache.commons.mail.HtmlEmail;

public class EnviaEmail implements Runnable {
	private String email;
	private String mensagem;
	private String assunto;
	
	public EnviaEmail(String email, String mensagem, String assunto) {
		super();
		this.email = email;
		this.mensagem = mensagem;
		this.assunto = assunto;
	}
	public void enviarEmail(){
		try {
			HtmlEmail eemail = new HtmlEmail();
			eemail.setHostName("smtp.gmail.com"); // o servidor SMTP para envio do e-mail
			eemail.setSmtpPort(587);
			eemail.setStartTLSEnabled(true);
			eemail.setDebug(true);
			//				email.setSocketTimeout(25000);
			eemail.setAuthentication("evolutionsoftwarehouse@gmail.com", "pidsevolution");
			eemail.setFrom("evolutionsoftwarehouse@gmail.com","Evolution");
			eemail.setSubject(assunto);
			eemail.setHtmlMsg(mensagem);
			eemail.addTo(email);
			eemail.send(); //envia o e-mail
		} catch (EmailException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void run() {
		enviarEmail();
	}

}
