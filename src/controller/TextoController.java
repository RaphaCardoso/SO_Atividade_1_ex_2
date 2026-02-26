package controller;

public class TextoController {

	public TextoController() {
	super();
	}
	
	public void separadorTexto(String frase, String delimitador) {
		String [] vetor = frase.split(delimitador);
		
		int partes = 0;
		
		for(String s : vetor) {
			partes++;
			System.out.println(s);
		}
		
		System.out.printf("Frase foi separada em %s partes",partes );
	
	}

}
