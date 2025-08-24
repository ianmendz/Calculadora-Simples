package application;

import java.util.Scanner;
import entities.Math;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Math math = new Math();
		
		String operacao;

		System.out.println("Qual operacão deseja executar? (soma/subtracao/multiplicacao/divisao)");
		operacao = sc.nextLine();    
		
		if (operacao.equals("soma")) {
			
			System.out.println("Qual número será somado? ");
			math.setTotal(sc.nextDouble());
			
			System.out.println("Quantos numeros serão somados? ");
			int rep = sc.nextInt();
			
			for (int i=0 ; i<rep ; ++i) {
				System.out.println("Digite o número: ");
				math.sumTotal(sc.nextDouble());
				}
			
		} else if (operacao.equals("subtracao")) {
				
			System.out.println("Qual número será subtraido? ");
			math.setTotal(sc.nextDouble());
			
			System.out.println("Quantos numeros irão subtrair? ");
			int rep = sc.nextInt();
			
			for (int i=0 ; i<rep ; ++i) {
				System.out.println("Digite o número: ");
				math.subtrTotal(sc.nextDouble());
				}
			
				
		} else if (operacao.equals("multiplicacao")) {
			
			System.out.println("Qual número será multiplicado? ");
			math.setTotal(sc.nextDouble());
			
			System.out.println("Digite o quanto quer multiplicar: ");
			math.multTotal(sc.nextDouble());
			
		} else if (operacao.equals("divisao")) {
			
			System.out.println("Qual número será dividido? ");
			math.setTotal(sc.nextDouble());
			
			System.out.println("Digite o quanto quer dividir: ");
			math.divTotal(sc.nextDouble());
			
		}
			
		System.out.printf("O total é: %f", math.getTotal());
		
		sc.close();
	}
}