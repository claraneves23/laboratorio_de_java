package business;

public class Gato extends Animal{

	  public Gato(String nome) {
	        super(nome);
	    }

	    public void miar(){
	        System.out.println("miau miau");
	    }

	    @Override
	    public void brincar() {
	        System.out.println("Arranhar o arranhador");
	    }
}
