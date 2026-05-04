package pooPolimorfismo;

public class TriAtleta extends Pessoa implements ICiclista, INadador, ICorredor{
	
	int competicoes;

	//Métodos Construtores
	public TriAtleta(String nome, int idade, int competicoes) {
		super(nome, idade); // Pessoa(nome, idade)
		this.competicoes = competicoes;
	}
	
	public TriAtleta(String nome, int idade) {
		super(nome, idade);
	}

	public int getCompeticoes() {
		return competicoes;
	}

	public void setCompeticoes(int competicoes) {
		this.competicoes = competicoes;
	}
	
	public void competicoesConcluidas() {
		System.out.println("Competições Conluídas: " + this.competicoes);
		//Nesse primeiro metodo ele asome que a qtd de competiçoes é a mesma que as concluidas
	}
	
	//Polimorfismo de sobrecarga (sobrecarga de metodo)
	public void competicoesConcluidas(int numero) {
		System.out.println("Competições Concluidas: " + numero);
		//Nessa sobrecarga me da a flexibilidade de definir quantas competiçoes foram concluidas
	}
	
	//Polimorfismo de Sobrescrita (Sobrescrita de Metodo)
	public void visualizar() { //pego o metodo exatamente igual que foi declarado na classe mãe
		super.visualizar(); //invoco chamo o metodo visualizar da classe mãe
		System.out.println("Competições: " + this.competicoes); //inclui um novo comportamento ao metodo visualizar
	}
	
	//Metodos implementados da interface
	public void pedalar() {
		System.out.println("Estou pedalando..");
	}

	@Override //Anotação - Etiqueta de Dados/Info
	public String aquecer() {
		return "Estou me aquecendo ...";
	}

	@Override
	public void correr() {
		System.out.println("Correndo ...");
	}

	@Override
	public void nadar(int distancia) {
		System.out.println("Vou nadar " + distancia + "km.");	
	}	
}