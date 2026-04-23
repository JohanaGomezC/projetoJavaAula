package lacoRepeticao;

import java.util.Scanner;

public class ExemploWhile {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);
		int numero1, numero2, resultado;
		String continua = ""; // variavel que recebe texto

		// continua == "" nao e uma comparaçao que possa ser feita com String por isso
		// precisamos o equals

		// o valor de continua é igual a N?
		// sim, é n
		// ! true => false

		// numero(0) == 1 com int sim posso fazer a comparaçao con ==

		while (!continua.equalsIgnoreCase("n")) {
			// equalsIgnoreCase = faz a comparaçao ignorando maiusculas e minusculas

			System.out.println("Digite primeiro valor: ");
			numero1 = leia.nextInt();

			System.out.println("Digite segundo valor: ");
			numero2 = leia.nextInt();

			resultado = numero1 + numero2;

			System.out.println("O resultado da soma é: " + resultado);

			System.out.println("Deseja continuar? (s/n)");
			continua = leia.next();

		}

	}

}
