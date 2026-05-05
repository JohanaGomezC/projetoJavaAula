package excecoes;

public class Exemplo3 {

	public static void main(String[] args) throws ExcecaoSimples{
		//throws ExcecaoSimples essa parte fala que o metodo pode lançar a exceçao que eu criei
		
		String nomes[] = { "João", "Maria", "Pedro", "Manuela" };

		try {
			for (int i = 0; i < nomes.length; i++) {
				System.out.println(nomes[i]);
			}
			throw new ExcecaoSimples("Exceção Simples!");
			
		} catch (ArrayIndexOutOfBoundsException e) { // Exceçao "voce ingressou numa casa que não existe"
			System.err.println("\nExceção: " + e);
			System.out.println("\nPosição Inválida");
		} catch(ExcecaoSimples e) {
			System.out.println(e.getMessage());
		}
		
		throw new ExcecaoSimples("Exceção Simples!"); 
		// Eu como dev decido lançar uma exceçao que o Java não tem como prever

	}

}
