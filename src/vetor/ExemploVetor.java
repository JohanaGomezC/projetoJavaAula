package vetor;

public class ExemploVetor {

	public static void main(String[] args) {
		
		// sempre que ver [] provavelmente seja um vetor
		// inicializando o vetor com valores
		String vetorCachorros[] = {"Boxer","Pastor Alemão", "Pinscher", "Husky", "Corgi"}; 
		
		//saida de dados, monstra ao usuario o dado de cada posiçao do vetor
		// vetores constumar ir acompanhado de for ja que facilita a exibiçao dos 

		for(int numero = 0; numero < 5; numero++) {
			System.out.println((numero + 1) + "º elemento: " + vetorCachorros[numero]);
		}
        
	}
	

}
