package estruturaCase;

import java.util.Scanner;

public class Exemplo01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner ler = new Scanner (System.in);
		
		System.out.println("Escolha um número entre 1 e 3");
		int numero = ler.nextInt();
		
		switch (numero) {
		case 1:
			System.out.println("O número escolhido foi: 1");
			break;
		case 2: 
			System.out.println("O número escolhido foi: 2");
			break;
		case 3:
			System.out.println("O número escolhido foi: 3");
			break;
		
			default: 
				System.out.println("O número escolhido é invalido! Digite o número entre 1 a 3");
		ler.close();		
		}
		
	}

}
