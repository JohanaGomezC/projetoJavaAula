package lacoRepeticao;

import java.util.Scanner;

public class ExemploFor {

	public static void main(String[] args) {

		// variaveis
		int contador;
		String nome;
		Scanner leia = new Scanner(System.in);

		for (contador = 1; contador < 4; contador++) { // ++ indica o incremento de 1 para cada repetiçao

			System.out.println("\nDigite o " + contador + "º nome"); // \n operador de escape que gera quebra de linha
			nome = leia.nextLine();
			System.out.println("O " + contador + "º nome é: " + nome);
			
		} 

	}

}
