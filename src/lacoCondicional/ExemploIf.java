package lacoCondicional;

import java.util.Scanner;

public class ExemploIf {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		int idade; // 0,1,2...
		
		System.out.println("Digite sua idade: ");
		idade = leia.nextInt();
		
		if(idade < 18) {
			System.out.println("Voce não pode dirigir.");
		}

	}

}
