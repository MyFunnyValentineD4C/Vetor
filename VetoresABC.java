package vetor;

import java.util.Scanner;

public class VetoresABC {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int valoresA [] = new int [5];
		int valoresB [] = new int [5];
		int somaA = 0;
		int somaB = 0;
		
		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um número " +(i+1) +":");
			valoresA [i] = ler.nextInt();
			somaA += valoresA[i];
		}
		for (int t = 0; t < 5; t++) {
			System.out.println("Informe mais números " +(t+1) +":");
			valoresB[t] = ler.nextInt();
			somaB += valoresB[t];
		}
		
		int somaC = somaA + somaB;
			
		System.out.println("Primeira Soma:");
		System.out.println(somaA);
		System.out.println("Segunda Soma:");
		System.out.println(somaB);
		System.out.println("Soma geral:");
		System.out.println(somaC);
		
		
		ler.close();
		
		
		
	}

}
