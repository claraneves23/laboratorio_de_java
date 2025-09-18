package business;

public abstract class Animal {
	 private String nome;
	    private Double peso;
	    private int idade;

	    public Animal(String nome) {
	        this.nome = nome;
	    }

	    public String getNome() {
	        return nome;
	    }

	    public Double getPeso() {
	        return peso;
	    }

	    public int getIdade() {
	        return idade;
	    }

	    public void setPeso(Double peso) {
	        this.peso = peso;
	    }

	    public void brincar(){
	        System.out.println("todo animal adora brincar");
	    }

	    public void setIdade(int idade) {
	        this.idade = idade;
	    }

	    @Override
	    public String toString() {
	        return "Animal{" +
	                "nome='" + nome + '\'' +
	                ", peso=" + peso +
	                ", idade=" + idade +
	                '}';
	    }
}
