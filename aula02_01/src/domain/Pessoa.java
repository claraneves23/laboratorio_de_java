package domain;

abstract class Pessoa {
	
	protected String nome;
	protected String email;
	
	public String getName() {
		return nome;
	}
	
	public String getEmail() {
		return email;
	}

	public Pessoa(String nome, String email) {
		this.nome = nome;
		this.email = email;
	}
	
	public String entrarNaSala() {
		return String.format(" %s com o email %s entrou na sala", nome, email);
	}
}
