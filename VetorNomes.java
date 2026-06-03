package vetor;

import java.util.Scanner;

public class VetorNomes {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		String [] nomes = new String [5];
		
		for (int i = 0; i < 5; i++) {
			System.out.println("Informe um nome " +(i + 1) +":");
			nomes[i] = ler.next();
		}
		for (int i = 0; i < 5; i++) {
			System.out.println(nomes[i]);
		}
		ler.close();
	}

}
