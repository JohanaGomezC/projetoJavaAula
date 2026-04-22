package entradaSaida;

import java.util.Scanner;

public class AulaOperadores {

	public static void main(String[] args) {
		
		//variaveis
		float celsius, fahrenheit;
		Scanner leia = new Scanner(System.in);
		
		//entrada de dados
		System.out.println("Insira a temperatura em Celsius: ");
		celsius = leia.nextFloat(); //28.3
		
		//processamento
		fahrenheit = celsius * 1.8f + 32;
		
		//saida
		System.out.println("A temperatura em Fahrenheit é: " + fahrenheit);

	}

}
