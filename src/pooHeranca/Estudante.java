package pooHeranca;

public class Estudante extends Pessoa {//Classe filha ou Derivada da Classe Pessoa - extends(herdar ou receber)
	
	//Atributos - ele sao protegidos para serem acessados so internamente
    private String matricula;
    private String curso;
    
    //Metodo Construtor - pega os parametros que ja tem os valores e os asigna aos Atributos
    
	public Estudante(String nome, int idade, String email, String matricula, String curso) {
		super(nome, idade, email); // super => Classe Mãe | Metodo construtor da Classe Mãe
		// Pessoa(nome, idade, email) é o jeito do metodo Estudante compartilhar a informaçao (atributos herdados) a Classe Mãe
		
		this.matricula = matricula;
		this.curso = curso;
	}
	
	// Métodos de Acesso/Especiais - 
	//get acessa de uma maneira protegida aos atributos - set permite mudar o valor do atributo de maneira segura
	
	public String getMatricula() {
		return matricula;
	}
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}
	public String getCurso() {
		return curso;
	}
	public void setCurso(String curso) {
		this.curso = curso;
	}

}
