package givwebservice.br.ueg.evolution.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.utils.Autenticador;
import br.ueg.evolution.utils.Retorno;

public class AutenticadorMobile extends Autenticador<Morador> {

	private HashMap<String, SessaoMobile> sessoes;
	private static AutenticadorMobile instancia;

	private AutenticadorMobile() {
		sessoes = new HashMap<>();
	}

	public static AutenticadorMobile getInstancia(){
		if(instancia == null){
			instancia = new AutenticadorMobile();
		}
		return instancia;
	}

	@Override
	public Retorno<Morador> salvarSessao(Morador morador) {
		SessaoMobile sessao = new SessaoMobile();
		sessao.setMorador(morador);
		sessao.setTempo(new Date());
		String identificador = sessao.getMorador().getUsuario() + new SimpleDateFormat("dd-MM-yy HH:mm").format(sessao.getTempo());
		String hash = null;
		try {
			byte[] identificadorDigested = MessageDigest.getInstance("MD5").digest(identificador.getBytes());
			StringBuilder hexString = new StringBuilder();
            for (byte b : identificadorDigested) {
              hexString.append(String.format("%02X", 0xFF & b));
            }
            hash = hexString.toString();
			sessoes.put(hash, sessao);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
			return new Retorno<>(false, "Não foi possível realizar o login");
		}
		return new Retorno<>(true,hash);
	}

	@Override
	public void finalizarSessao(String identificador) {
		sessoes.remove(identificador);
	}

	@Override
	public Retorno<Morador> getPessoa(String identificador) {
		SessaoMobile sessao = sessoes.get(identificador);
		if(sessao == null){
			return new Retorno<>(false, "Sessao expirada");
		}
		return new Retorno<Morador>(true, "", sessao.getMorador());
		
//		Calendar now = Calendar.getInstance();
//		Calendar start = Calendar.getInstance();
//		start.setTime (sessao.getTempo());
//		long milliseconds1 = start.getTimeInMillis();
//		long milliseconds2 = now.getTimeInMillis();
//		long diff = milliseconds2 - milliseconds1;
//		long minutosPassados = diff / (60 * 1000);
//		if(minutosPassados > 1){
//			finalizarSessao(identificador);
//			return null;
//		}else{
//			return sessao.getMorador();
//		}
	}

	@Override
	public Retorno<Morador> autenticar(String usuario, String senha) {
		Retorno<Morador> ret = super.autenticar(usuario, senha);
		if(ret.isOk() && ret.getLista().get(0).getPrimeiro_acesso()){
			ret.setOk(true);
			ret.setModelo(ret.getLista().get(0));
			ret.setMensagem("primeiroacesso");
		}
		return ret;
	}

	@Override
	protected String getTabela() {
		return "Morador";
	}

}
