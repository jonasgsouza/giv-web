package givwebservice.br.ueg.evolution;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

import br.ueg.evolution.controle.MoradorControle;
import br.ueg.evolution.controle.VisitaControle;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.modelo.Visita;
import br.ueg.evolution.modelo.Visitante;
import br.ueg.evolution.utils.Retorno;
import givwebservice.br.ueg.evolution.utils.AutenticadorMobile;
import givwebservice.br.ueg.evolution.utils.VisitanteMobile;

@WebService(targetNamespace = "http://evolution.ueg.br.givwebservice/", portName = "GIVServicePort", serviceName = "GIVServiceService")
public class GIVService {
	
	@WebMethod(operationName = "recuperarSenha", action = "urn:RecuperarSenha")
	@WebResult(name = "return")
	public Retorno<Morador> recuperarSenha(@WebParam(name = "arg0") String email){
		return AutenticadorMobile.getInstancia().recuperarSenha(email);
	}
	
	@WebMethod(operationName = "autenticar", action = "urn:Autenticar")
	@WebResult(name = "return")
	public Retorno<Morador> autenticar(@WebParam(name = "arg0") String usuario, @WebParam(name = "arg1") String senha){
		return AutenticadorMobile.getInstancia().autenticar(usuario, senha);
	}
	
	@WebMethod(operationName = "finalizarSessao", action = "urn:FinalizarSessao")
	@WebResult(name = "return")
	public void finalizarSessao(@WebParam(name = "arg0") String identificador){
		AutenticadorMobile.getInstancia().finalizarSessao(identificador);
	}
	
	@WebMethod(operationName = "getPessoaDaSessao", action = "urn:GetPessoaDaSessao")
	@WebResult(name = "return")
	public Retorno<Morador> getPessoaDaSessao(@WebParam(name = "arg0") String identificador){
		return AutenticadorMobile.getInstancia().getPessoa(identificador);
	}
	
	@WebMethod(operationName = "redefinirSenha", action = "urn:RedefinirSenha")
	@WebResult(name = "return")
	public Retorno<Morador> redefinirSenha(@WebParam(name = "arg0") Morador morador){
		Retorno<Morador> ret = new MoradorControle().alterar(morador);
		if(ret.isOk()){
			Retorno<Morador> retSalvarSessao = AutenticadorMobile.getInstancia().salvarSessao(morador);
			ret.setMensagem(retSalvarSessao.getMensagem());
		}
		return ret;
		
	}
	
	@WebMethod(operationName = "listarVisitantes", action = "urn:ListarVisitantes")
	@WebResult(name = "return")
	public Retorno<Visitante> listarVisitantes(@WebParam(name = "arg0") String identificador){
		Retorno<Morador> ret = AutenticadorMobile.getInstancia().getPessoa(identificador);
		if(ret.isOk()) {
			return new VisitanteMobile().listarVisitantes(ret.getModelo());
		}
		return new Retorno<>(ret.isOk(), ret.getMensagem());
	}
	
	@WebMethod(operationName = "gravarVisitante", action = "urn:GravarVisitante")
	@WebResult(name = "return")
	public Retorno<Visitante> gravarVisitante(@WebParam(name = "arg0") Visitante modelo, @WebParam(name = "arg1") String identificador){

		Retorno<Morador> ret = AutenticadorMobile.getInstancia().getPessoa(identificador);
		if(ret.isOk()) {
			modelo.setMorador(ret.getModelo());
			return new VisitanteMobile().gravar(modelo);	
		}
		
		return new Retorno<>(ret.isOk(), ret.getMensagem());
	}
	
	@WebMethod(operationName = "excluirVisitante", action = "urn:ExcluirVisitante")
	@WebResult(name = "return")
	public Retorno<Visitante> excluirVisitante(@WebParam(name = "arg0") Visitante modelo, @WebParam(name = "arg1") String identificador ){
		Retorno<Morador> ret = AutenticadorMobile.getInstancia().getPessoa(identificador);
		if(ret.isOk()) {
			modelo.setMorador(ret.getModelo());
			return new VisitanteMobile().excluir(modelo);
		}
		return new Retorno<>(ret.isOk(), ret.getMensagem());
	}
	
	@WebMethod(operationName = "salvarFoto", action = "urn:SalvarFoto")
	@WebResult(name = "return")
	public Retorno<Visitante> salvarFoto(@WebParam(name = "arg0") Morador morador, @WebParam(name = "arg1") String imagem_base64 ){
		return VisitanteMobile.salvarImagem(morador, imagem_base64);
	}
	
	@WebMethod(operationName = "pesquisarFoto", action = "urn:PesquisarFoto")
	@WebResult(name = "return")
	public Retorno<Visitante> pesquisarFoto(@WebParam(name = "arg0") Visitante visitante, @WebParam(name = "arg1") String identificador ){
		Retorno<Morador> ret = AutenticadorMobile.getInstancia().getPessoa(identificador);
		if(ret.isOk()) {
			visitante.setMorador(ret.getModelo());
			return new VisitanteMobile().pesquisarImagem(visitante);
		}
		return new Retorno<>(ret.isOk(), ret.getMensagem());
	}
	
	@WebMethod(operationName = "autorizarVisita", action = "urn:AutorizarVisita")
	@WebResult(name = "return")
	public Retorno<Visita> autorizarVisita(@WebParam(name = "arg0") Visita visita, @WebParam(name = "arg1") String identificador){
		Retorno<Morador> ret = AutenticadorMobile.getInstancia().getPessoa(identificador);
		Retorno<Visita> retVisita = new Retorno<>(false);
		if(ret.isOk()){
			visita.setMorador(ret.getModelo());
			retVisita = new VisitaControle().inserir(visita);
			if(retVisita.isOk()){
				return new Retorno<Visita>(true, visita.getId().toString());
			}
		}else{
			retVisita.setMensagem(ret.getMensagem());
		}
		return retVisita;
	}
	
	@WebMethod(operationName = "listarVisitas", action = "urn:ListarVisitas")
	@WebResult(name = "return")
	public Retorno<Visita> listarVisitas(@WebParam(name = "arg0") String identificador){
		Retorno<Morador> ret = AutenticadorMobile.getInstancia().getPessoa(identificador);
		if(ret.isOk()) {
			return new VisitaControle().listarVisitasPorMorador(ret.getModelo());
		}
		return new Retorno<>(ret.isOk(), ret.getMensagem());
	}
	
	
}
