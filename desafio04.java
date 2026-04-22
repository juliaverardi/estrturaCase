package estruturaCase;

import java.util.Scanner;

public class desafio04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ler = new Scanner(System.in);

		System.out.println("Informe o ano a ser verificado: ");
		int ano = ler.nextInt();

		String resultado = ano % 4 == 0 ? " O ano: "+ ano +" é bissexto!" : " O ano: "+ ano +" não e bissexto!";
		System. out.println(resultado);
		ler.close();
	}

}
