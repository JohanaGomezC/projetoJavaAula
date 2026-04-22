package lacoCondicional;

import java.util.Scanner;

public class ExemploIfElse {

	public static void main(String[] args) {
		
		//declaraçao variaveis
		float nota1, nota2, media;
		Scanner leia = new Scanner(System.in);
		
		//entrada de dados
		System.out.println("Digite a primeita nota: ");
		nota1 = leia.nextFloat();
		
		System.out.println("Digite a segunda nota: ");
		nota2 = leia.nextFloat();
		
		// processamento
		media = (nota1 + nota2)/ 2;
		
		//condicional  no if - else o else sempre executa a condiçao negativa
		if(media >= 6) {
			System.out.println("Parabens, pessoa participante aprovada!"); 
		}else { 
			System.out.println("Infelizmente, a pessoa participante foi reprovada.");
		}

	}

}
