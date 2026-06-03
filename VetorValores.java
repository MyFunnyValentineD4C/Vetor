package vetor;

import java.util.Scanner;

public class VetorValores {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int valores [] = new int [5];
		int soma = 0;
		
		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um valor " +(i+1) +":");
			valores[i] = ler.nextInt();
			soma += valores[i];
		}
		if (soma > 30) {
			System.out.println(+soma);
			System.out.println("A soma foi maior que trinta");
		}
		else {
			System.out.println("A soma não foi maior que trinta");
		}

		ler.close();
	}

}
