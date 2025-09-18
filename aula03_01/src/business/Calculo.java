package business;

public abstract class Calculo implements ICalculo{
	
	protected float valor1, valor2, resultado;
	
	public float getValor1() {
		return valor1;
	}
	
	public float getValor2() {
		return valor2;
	}

	public float getResultado() {
		return resultado;
	}

	public Calculo(float valor1, float valor2) {
		this.valor1 = valor1;
		this.valor2 = valor2;
	}
}
