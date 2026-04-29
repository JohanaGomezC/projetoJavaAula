package poo;

public class TestaCarro {

	public static void main(String[] args) {
		
		// Instanciamento | Instanciar um objeto
		Carro c1 = new Carro("Kombi", 4, 4, "Modelo XYZ"); // chamando a class do molde c1 e um objeto.
		Carro c2 = new Carro("Toyota", 2, 4, "Modelo Supra"); // se tivese outro carro
		
		//atribuindo valores as caracteristicas do objeto, mediante outros metodos
		
		/* c1.setMarca("Kombi");
		c1.setPortas(4);
		*/
		
		c1.locomover();
		
		System.out.println("Marca: " + c1.getMarca());
		System.out.println("Qtd. Portas: " + c1.getPortas());
		System.out.println(c1.parar());
		//aqui precisei ussar println porque no molde usei public String que não retorna.	
		
		System.out.println("  ");
		
		System.out.println("Marca: " + c2.getMarca());
		System.out.println("Qtd. Portas: " + c2.getPortas());
	
	}

}
