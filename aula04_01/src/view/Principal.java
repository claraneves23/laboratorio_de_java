package view;

import business.Quadrado;
import business.Figura;

public class Principal {
	
	public static void main(String[] args) {
		
		Quadrado quadradoUp = new Quadrado();
		quadradoUp.setLado(5);
		
		Figura figuraUp = quadradoUp;
		System.out.println(String.format("[Upcasting] area da figura: %.2f cm²", figuraUp.calcularArea()));
		
		Figura figuraDown = new Quadrado();
	    Quadrado quadradoDown = (Quadrado)figuraDown;
	    quadradoDown.setLado(7);
	    
	    System.out.println(String.format("[Downcasting] area do quadrado: %.2f cm²", quadradoDown.calcularArea()));
		
		

	}
}
