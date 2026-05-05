package excecoes;

public class ExcecaoSimples extends Exception { // ExcecaoSimples herda de Exception

	// atributos
	private static final long serialVersionUID = 1L;
	// private e o jeito de voltar seguro o atrbuto, static indica que o
	// serialVersionUID ele e indepente não esta preso unicamente a classe
	// ExcecaoSimples
	// final indica que esse atributo não pode ser herdado, long um numero que
	// aceita num muito grandes
	// serialVersionUID é obrigatorio por sempre que uma classe herdar de uma
	// exception

	// metodo construtor
	public ExcecaoSimples() {
	}
	// e o contrutor padrão que não recebe informação, então não permite mostrar uma
	// mensagem

	// metodo contrutor
	public ExcecaoSimples(String mensagem) {
		super(mensagem);
		// um segundo construtor me permite preencher informação e monstrar uma mensagem
		// para orientar o usuario sobre a exceção
	}
	//nota: depende da necessidade eu posso ou não criar um construtor que receba ou não informação
}
