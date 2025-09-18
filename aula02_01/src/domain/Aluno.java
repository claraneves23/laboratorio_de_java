package domain;

public class Aluno extends Pessoa{
	
	private int RA;

	public int getRA() {
		return RA;
	}

	public Aluno(String nome, String email, int RA) {
		super(nome, email);
		this.RA = RA;
	}

}
