package view;

import java.util.Scanner;

import controller.TextoController;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite a frase que será separada: ");
		String frase = scanner.next();
		
		System.out.println("Digite o separador para a frase: ");
		String delimitador = scanner.next();
		
		TextoController txt = new TextoController();
			
		txt.separadorTexto(frase, delimitador);	
	}

}
