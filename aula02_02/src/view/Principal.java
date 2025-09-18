package view;

import business.Cachorro;
import business.Gato;

public class Principal {
	 public static void main(String[] args) {

	        Gato gato1 = new Gato("Mingau");
	        gato1.setIdade(2);
	        gato1.setPeso(5.2);
	        gato1.brincar();
	        System.out.println(gato1.toString());

	        Gato gato2 = new Gato("Bichento");
	        gato2.setIdade(1);
	        gato2.setPeso(4.2);
	        gato2.brincar();
	        System.out.println(gato2.toString());

	        Cachorro cao = new Cachorro("Toto");
	        cao.setIdade(3);
	        cao.setPeso(8.2);
	        cao.brincar();
	        System.out.println(cao.toString());
	        Cachorro cao2 = new Cachorro("Rex");
	        cao2.setIdade(4);
	        cao2.setPeso(2.2);
	        cao2.brincar();
	        System.out.println(cao2.toString());



	    }
}
