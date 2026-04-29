package poo;

//a class é so o molde
public class Carro {
	
	//atributos
	private String marca;
	private int rodas;
	private int portas;
	private String modelo_motor;
	
	//Método Construtor - e meio que um formulario e o jeito de preencher os atributos
	public Carro(String marca, int rodas, int portas, String modelo_motor) {
		this.marca = marca; //This => classe
		this.rodas = rodas; // Carro.rodas = Parametro rodas
		this.portas = portas;
		this.modelo_motor = modelo_motor;
	}
	
	// Métodos de Acesso/Especiais - (Get - Pega / Set - Coloca)
	public String getMarca() { // aqui crio uma função para conseguir ingressar ao atributo sem ingresar diretamente
		return marca;
	}
	public void setMarca(String marca) { // declaro a variavel que vai dar valor ao atributo
		this.marca = marca; // This - Essa Classe.
		//this.marca = Carro.marca pega o valor do parametro marca e atribui ao atributo marca.
	}
	public int getRodas() {
		return rodas;
	}
	public void setRodas(int rodas) {
		this.rodas = rodas;
	}
	public int getPortas() {
		return portas;
	}
	public void setPortas(int portas) {
		this.portas = portas;
	}
	public String getModelo_motor() {
		return modelo_motor;
	}
	public void setModelo_motor(String modelo_motor) {
		this.modelo_motor = modelo_motor;
	}
	
	
	//Métodos(comportamentos)
	public void locomover() { 
		//Aqui não uso static porque ele tem uma relação com um objeto ele depende dele nao e independente.
		System.out.println("Estou me locomovendo... ");	
	}
	public String parar() { // existem outros tipos de pubic que posso utilizar.
		return "Estou parando"; 
		//nesse metodo ele so retorna não imprime por tanto se preciso mostrar preciso ussar o System.out.println.
		
	}
}
