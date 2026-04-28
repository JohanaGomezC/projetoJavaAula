package metodos;

import metodoExterno.ExemploMetodoExterno;

public class ExemploMetodos {

	public static void main(String[] args) {
		int resultado = somar(2, 5); // chamando o metodo somar
		System.out.println("O primeiro resultado: " + resultado); //asinando o metodo a uma variavel
		System.out.println("O segundo resultado: " + somar(5, 7)); // mostrando o resultado direto
		
		mensagem();//chamando o metodo sem retorno
		
		saudacao("Bom dia, Turma");
		//chamando metodo sem retorno, nesse caso e preciso indicar o argumento(parametro)
		
		ExemploMetodoExterno.info();
		//uso de um metodo de outro pacote, sempre preciso importar o metodo para poder usalo
	
	}

	// criando um metodo que faça soma de numeros
	public static int somar(int num1, int num2) { // essa linha se chama Assinatura do método
		// logica do metodo
		return num1 + num2;
	}
	
	public static void mensagem() { //metodo void que nao tem nenhum retorno.
		System.out.println("Esse método não tem retorno (void)");
	}
	public static void saudacao(String msg) { // metodo sem retorno com entrada de parametro(argumento)
		System.out.println(msg);
		
	}
	 
}
