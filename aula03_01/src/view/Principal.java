package view;

import java.util.Scanner;

import business.Adicao;
import business.Divisao;
import business.Multiplicacao;
import business.Subtracao;

public class Principal {
	
public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Escolha opção 1 para adição, 2 para subtração, 3 para Multiplicação e 4 para Divisão");
		int opcao = sc.nextInt();
		
		System.out.println("Defina o valor 1");
		float valor1 = sc.nextFloat();
		
		System.out.println("Defina o valor 2");
		float valor2 = sc.nextFloat();
		
		switch(opcao) {
			case 1:
				Adicao soma = new Adicao(valor1, valor2);
				soma.calcular();
				System.out.println(soma.getResultado());
				break;
			
			case 2:
				Subtracao sub = new Subtracao(valor1, valor2);
				sub.calcular();
				System.out.println(sub.getResultado());
				break;
				
			case 3:
				Multiplicacao produto = new Multiplicacao(valor1, valor2);
				produto.calcular();
				System.out.println(produto.getResultado());
				break;
				
			case 4:
				Divisao div = new Divisao(valor1, valor2);
				div.calcular();
				System.out.println(div.getResultado());
				break;
			
			default:
				System.out.println("Opção inválida");
				break;
		}

	}
}
