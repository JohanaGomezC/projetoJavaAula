package entradaSaida;

import java.util.Scanner; // importando a classe Scanner para dentro da minha classe

public class AulaScanner {

	public static void main(String[] args) {
		
		//declarando as Variaveis
		Scanner leia = new Scanner(System.in);
		String nome;
		
		//entrada de dados
		System.out.println("Digite o seu nome: ");
		
		//processamento
		nome = leia.nextLine();
		
		//saida de dados
		System.out.println("Bom dia, " + nome + "."); //(+) concatenante

	}

}
