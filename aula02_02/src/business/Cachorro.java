package business;

public class Cachorro extends Animal{
	
	 public Cachorro(String nome) {
	        super(nome);
	    }

	    public void latir(){
	        System.out.println("Au au au");
	    }

	    @Override
	    public void brincar() {
	        System.out.println("Pegar a bolinha");
	    }
}
