package br.ueg.evolution.utils;

import java.util.ArrayList;
import java.util.Random;

import br.ueg.evolution.controle.GestorCondominioControle;
import br.ueg.evolution.controle.MoradorControle;
import br.ueg.evolution.controle.MotivoControle;
import br.ueg.evolution.controle.PorteiroControle;
import br.ueg.evolution.controle.TelefoneControle;
import br.ueg.evolution.modelo.GestorCondominio;
import br.ueg.evolution.modelo.Morador;
import br.ueg.evolution.modelo.Motivo;
import br.ueg.evolution.modelo.Porteiro;
import br.ueg.evolution.modelo.Telefone;

public class AutoCrud {

	
	public static void main(String[] args) {
		salvarGestores();
		salvarMotivos();
	}
	
	private static void salvarMotivos() {
		
		MotivoControle ctrlMotivo = new MotivoControle();
		for (Motivo motivo : getMotivos()) {
			ctrlMotivo.inserir(motivo);
		}
	}

	private static ArrayList<Motivo> getMotivos(){
		ArrayList<Motivo> lista = new ArrayList<>();
		lista.add(new Motivo(null, "Visitante chegou fora do período previsto."));
		lista.add(new Motivo(null, "Morador ausente durante a chegada do visitante."));
		lista.add(new Motivo(null, "Não foi possível comunicar com o morador."));
		lista.add(new Motivo(null, "Condutor não possui carteira de habilitação."));
		lista.add(new Motivo(null, "Veículo utilizado é diferente do informado."));
		lista.add(new Motivo(null, "Não foi encontrada a foto do visitante."));
		return lista;
	}
	public static Retorno<GestorCondominio> salvarGestores(){
		
		Retorno<GestorCondominio> ret = new Retorno<>();
		ArrayList<GestorCondominio> gestores = getGestores();
		GestorCondominioControle ctrlGestor = new GestorCondominioControle();
		for (GestorCondominio gestorCondominio : gestores) {
			ret = ctrlGestor.inserir(gestorCondominio);
			if(ret.isOk()) {
				salvarMoradores(gestorCondominio);
			}
			
			if(ret.isOk()) {
				salvarPorteiros(gestorCondominio);
			}
			System.out.println(ret.getMensagem());
		}
		return ret;
	}
	public static Retorno<Porteiro> salvarPorteiros(GestorCondominio gestorCondominio){

		Retorno<Porteiro> ret = new Retorno<>();
		ArrayList<Porteiro> gestores = getPorteiros(gestorCondominio);
		PorteiroControle ctrlPorteiro = new PorteiroControle();
		for (Porteiro porteiro : gestores) {
			ret = ctrlPorteiro.inserir(porteiro);
			System.out.println(ret.getMensagem());
		}
		return ret;
	}
	
	
	private static ArrayList<Porteiro> getPorteiros(GestorCondominio gestorCondominio) {
		ArrayList<Porteiro> lista = new ArrayList<>();
		
		Porteiro porteiro = new Porteiro();
		porteiro.setGestor(gestorCondominio);
		porteiro.setAtivo(true);
		porteiro.setNome("Erick Henrique Drumond");
		porteiro.setCpf("88983645121");
		porteiro.setUsuario("88983645121");
		porteiro.setSenha("a88983645121");
		lista.add(porteiro);
		
		Porteiro porteiro2 = new Porteiro();
		porteiro2.setGestor(gestorCondominio);
		porteiro2.setAtivo(true);
		porteiro2.setNome("Augusto Erick da Cunha");
		porteiro2.setCpf("89701918100");
		porteiro2.setUsuario("89701918100");
		porteiro2.setSenha("a89701918100");
		lista.add(porteiro2);
		
		Porteiro porteiro3 = new Porteiro();
		porteiro3.setGestor(gestorCondominio);
		porteiro3.setAtivo(true);
		porteiro3.setNome("Aparecida Amanda Heloisa da Rocha");
		porteiro3.setCpf("52214631135");
		porteiro3.setUsuario("52214631135");
		porteiro3.setSenha("a52214631135");
		lista.add(porteiro3);
		
		Porteiro porteiro4 = new Porteiro();
		porteiro4.setGestor(gestorCondominio);
		porteiro4.setAtivo(true);
		porteiro4.setNome("Porteiro  André Victor");
		porteiro4.setCpf("68027868009");
		porteiro4.setUsuario("68027868009");
		porteiro4.setSenha("a123456");
		lista.add(porteiro4);
		return lista;
	}

	public static Retorno<Morador> salvarMoradores(GestorCondominio gestorCondominio){
		Retorno<Morador> ret = new Retorno<>();
		ArrayList<Morador> moradores = getMoradores(gestorCondominio);
		MoradorControle ctrlMorador = new MoradorControle();
		for (Morador morador : moradores) {
			ret = ctrlMorador.inserir(morador);
			if(ret.isOk()) {
				salvarTelefones(morador);
			}
			System.out.println( ret.getMensagem()) ;
		}
		
		return ret;
	}
		
	public static Retorno<Telefone> salvarTelefones(Morador morador){
		Retorno<Telefone> ret = new  Retorno<>(true);
		TelefoneControle ctrlTelefone = new TelefoneControle();
		for (Telefone telefone : getTelefones(morador)) {
			ret = ctrlTelefone.inserir(telefone);
		} 
		
		return ret;
	}
		
		
	public static ArrayList<GestorCondominio> getGestores(){
		
		ArrayList<GestorCondominio> lista = new ArrayList<>();
		
		GestorCondominio gestor = new GestorCondominio();
		gestor.setAtivo(true);
		gestor.setEmail("jiagomonteiro@tvglobo.com.br");
		gestor.setNome("José Rodrigo Tiago Monteiro");
		gestor.setCpf("70034269193");
		gestor.setUsuario("70034269193");
		gestor.setSenha("a70034269193");
		lista.add(gestor);
		
		
		GestorCondominio gestor2 = new GestorCondominio();
		gestor2.setAtivo(true);
		gestor2.setEmail("larissacaales@eccofibra.com.br");
		gestor2.setNome("Larissa Carolina Sales");
		gestor2.setCpf("17812214133");
		gestor2.setUsuario("17812214133");
		gestor2.setSenha("a17812214133");
		lista.add(gestor2);
		
		GestorCondominio gestor3 = new GestorCondominio();
		gestor3.setAtivo(true);
		gestor3.setEmail("rosaes@alvesbarcelos.com.br");
		gestor3.setNome("Rosa Aparecida Malu Gomes");
		gestor3.setCpf("16115698189");
		gestor3.setUsuario("16115698189");
		gestor3.setSenha("a16115698189");
		lista.add(gestor3);
		

		GestorCondominio gestor4 = new GestorCondominio();
		gestor4.setAtivo(true);
		gestor4.setEmail("andre.victorueg@gmail.com");
		gestor4.setNome("Gestor - André Victor Silva");
		gestor4.setCpf("24852345074");
		gestor4.setUsuario("24852345074");
		gestor4.setSenha("a123456");
		lista.add(gestor4);
		
		return lista;
	}
	
	public static ArrayList<Morador> getMoradores(GestorCondominio gestor){
		ArrayList<Morador> lista = new ArrayList<>();
		
		Morador morador = new Morador();
		morador.setAtivo(true);
		morador.setEmail("marva-99@caiuas.com.br");
		morador.setCpf("33139456190");
		morador.setUsuario("33139456190");
		morador.setNome("Mariane Gabrielly da Silva");
		morador.setGestor(gestor);
		morador.setEndereco("Praça Gomes de Souza Ramos Setor Central Anápolis ");
		morador.setSenha("a33139456190");
		morador.setPrimeiro_acesso(false);
		lista.add(morador);
		
		Morador morador2 = new Morador();
		morador2.setAtivo(true);
		morador2.setEmail("larabiancabarbosa@engemed.com");
		morador2.setCpf("06822176110");
		morador2.setUsuario("06822176110");
		morador2.setNome("Lara Bianca Barbosa");
		morador2.setGestor(gestor);
		morador2.setEndereco("Rua Elza Zago Residencial Alphaville Anápolis ");
		morador2.setSenha("a06822176110");
		morador2.setPrimeiro_acesso(false);
		lista.add(morador2);
		
		Morador morador3 = new Morador();
		morador3.setAtivo(true);
		morador3.setEmail("fernandonferreira@foz.com.br");
		morador3.setCpf("35871195113");
		morador3.setUsuario("35871195113");
		morador3.setNome("Fernando Bento Martin Ferreira");
		morador3.setGestor(gestor);
		morador3.setEndereco("Rua Mógno  Residencial Portal do Cerrado Anápolis");
		morador3.setSenha("a35871195113");
		morador3.setPrimeiro_acesso(false);
		lista.add(morador3);
		

		Morador morador4 = new Morador();
		morador4.setAtivo(true);
		morador4.setEmail("pedroca2@superigi.com.br");
		morador4.setCpf("74641928185");
		morador4.setUsuario("74641928185");
		morador4.setNome("Pedro Cauã Mendes");
		morador4.setGestor(gestor);
		morador4.setEndereco("Rua Copa 20 Residencial Copacabana Anápolis");
		morador4.setSenha("a74641928185");
		morador4.setPrimeiro_acesso(false);
		lista.add(morador4);
		
		Morador morador5 = new Morador();
		morador5.setAtivo(true);
		morador5.setEmail("samueldiogo@gmx.ca");
		morador5.setCpf("23816532101");
		morador5.setUsuario("23816532101");
		morador5.setNome("Samuel Diogo Bento Silva");
		morador5.setGestor(gestor);
		morador5.setEndereco("Avenida Fernando Costa Vila Jaiara Anápolis");
		morador5.setSenha("a23816532101");
		morador5.setPrimeiro_acesso(false);
		lista.add(morador5);
		
		Morador morador6 = new Morador();
		morador6.setAtivo(true);
		morador6.setEmail("andre.victorueg@gmail.com");
		morador6.setCpf("70288657110");
		morador6.setUsuario("70288657110");
		morador6.setNome("Morador - André Victor");
		morador6.setGestor(gestor);
		morador6.setEndereco("Rua oliverio jose de almeida");
		morador6.setSenha("a123456");
		morador6.setPrimeiro_acesso(true);
		lista.add(morador6);
		return lista;
	}
	
	public static ArrayList<Telefone> getTelefones(Morador morador){
		ArrayList<Telefone> lista = new ArrayList<>();
	
		Telefone telefone = new Telefone();
		telefone.setMorador(morador);
		telefone.setNumero("6229220047");
		lista.add(telefone);

		Telefone telefone2 = new Telefone();
		telefone2.setMorador(morador);
		telefone2.setNumero("62995230470");
		lista.add(telefone2);
		
		Telefone telefone3 = new Telefone();
		telefone3.setMorador(morador);
		telefone3.setNumero("6227476943");
		lista.add(telefone3);
		
		Telefone telefone4 = new Telefone();
		telefone4.setMorador(morador);
		telefone4.setNumero("62994870120");
		lista.add(telefone4);
		
		return lista;
	}
	
	public static String getNome() {
		ArrayList<String> nomes = new ArrayList<>();
		nomes.add("André Victor Silva Freire");
		nomes.add("André Luiz");
		nomes.add("Vitoria Maria Santos");
		nomes.add("Julia Clara Martins");
		nomes.add("Jorge Baldez Silva");
		Random random = new Random();
		
		return nomes.get(random.nextInt(nomes.size()));
	}
	public static String getCpf() {
		
		ArrayList<String> cpfs = new ArrayList<>();

		cpfs.add("70288657110");
		cpfs.add("70288657111");
		cpfs.add("70288657112");
		cpfs.add("70288657113");
		cpfs.add("70288657114");
		Random random = new Random();
		
		return cpfs.get(random.nextInt(cpfs.size()));
	}

}
