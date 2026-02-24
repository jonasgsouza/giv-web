package br.ueg.evolution.teste;

import java.util.ArrayList;
import java.util.List;

import br.ueg.evolution.controle.GestorCondominioControle;
import br.ueg.evolution.controle.PorteiroControle;
import br.ueg.evolution.modelo.GestorCondominio;
import br.ueg.evolution.modelo.Porteiro;
import br.ueg.evolution.utils.HibernateUtils;
import br.ueg.evolution.utils.Retorno;

public class Teste {

	public static void main(String[] args) {
//				inserirPorteiro();
		//		alterarPorteiro();
		//		excluirPorteiro();
//		verificarLazyInitialization();

//		validarPorteiro1();
//		validarPorteiro2();
		PorteiroControle c = new PorteiroControle();
		Porteiro p = new Porteiro();
		p.setCpf("75139359120");
//		p.setNome("João");
		System.out.println(c.listar(p).getLista());
	}

	private static void validarPorteiro2() {
		PorteiroControle controle = new PorteiroControle();
		Porteiro p = controle.listar(null).getLista().get(0);
		Retorno<Porteiro> ret = controle.validar(p);
		System.out.println(ret.isOk() + ": " + ret.getMensagem());
	}

	public static void validarPorteiro1(){
		Porteiro p = new Porteiro();
		p.setCpf("75139359121");
		p.setNome("João");
		p.setUsuario(p.getCpf());
		p.setGestor(new GestorCondominio());
		p.setSenha("1234567890A");
		p.setAtivo(true);
		PorteiroControle controle = new PorteiroControle();
		Retorno<Porteiro> ret = controle.validar(p);
		System.out.println(ret.isOk() + ": " + ret.getMensagem());
	}
	
	public static void inserirPorteiro(){
		Porteiro p = new Porteiro();
		p.setCpf("12345678909");
		p.setNome("Carlos");
		p.setUsuario(p.getCpf());
		p.setSenha("123456A");
		p.setAtivo(true);

		GestorCondominio gestor = null;
		GestorCondominioControle gestorControle = new GestorCondominioControle();
		List<GestorCondominio> gestores = gestorControle.listar(null).getLista();
		if(gestores.size() > 0){
			gestor = gestores.get(0);
		}else{
			gestor = new GestorCondominio();
			gestor.setAtivo(true);
			gestor.setNome("Gestor Cleber");
			gestor.setSenha("123");
			gestor.setUsuario("um usuario");
			gestorControle.inserir(gestor);
		}

		p.setGestor(gestor);
		ArrayList<Porteiro> porteiros = new ArrayList<Porteiro>();
		porteiros.add(p);
//		gestor.setPorteiros(porteiros);
		PorteiroControle controle = new PorteiroControle();
		System.out.println(controle.inserir(p).getMensagem());
	}

	public static void alterarPorteiro(){
		PorteiroControle controle = new PorteiroControle();
		Porteiro p = controle.listar(null).getLista().get(0);
		p.setNome("Nome alterado");
		System.out.println(controle.alterar(p).getMensagem());
	}

	public static void excluirPorteiro(){
		PorteiroControle controle = new PorteiroControle();
		Porteiro porteiro = controle.listar(null).getLista().get(0);
		System.out.println(controle.excluir(porteiro).getMensagem());
	}

	public static void verificarLazyInitialization(){
		GestorCondominio gestor = null;
		GestorCondominioControle gestorControle = new GestorCondominioControle();
		List<GestorCondominio> gestores = gestorControle.listar(null).getLista();
		gestor = gestores.get(0);
//		HibernateUtils.getInstancia().inicializar(gestor,gestor.getPorteiros(), gestor.getId_pessoa());
//		List<Porteiro> porteiros = gestor.getPorteiros();
//		for(Porteiro porteiro : porteiros){
//			System.out.println(porteiro.getNome());
//		}
	}

}
