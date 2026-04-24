package vetor;

import java.util.Scanner;

public class ExemploVetor2 {

	public static void main(String[] args) {
		
		int vetorNumeros[] = new int[3]; //inicializando vetor sem dados so defino o tamanho do vetor
		Scanner leia = new Scanner(System.in);
		
		// aqui o vetorNumeros inicia na casa 0
		for (int indice = 0; indice < 3; indice++ ) {
			System.out.println("Digite um numero: "); //pido la informaçao
			vetorNumeros[indice] = leia.nextInt(); 
			//leio a informaçao e indico o lugar do vetor que recebe o dado (numero = leia.nextInt();)
		}
		
		//saida de dados - mostrando os dados do vetor
		for (int indice = 0; indice < 3; indice++ ) {
			System.out.println((indice + 1) + "º elemento: " + vetorNumeros[indice]);
		}
		System.out.println("Tamanho do vetor: " + vetorNumeros.length);
	}

}
