package controller;

public class Metodos {

	public static String inverText (String texto) {
		
		// A recursão para quando sobra apenas uma letra em texto;
		if (texto.length () <= 1) {
			return texto;
		}
		
		// lógica = texto : "abc", guarda "c" e soma com recursão passando ("ab"), depois guarda "b" e soma com recursão passando ("a")
		// Depois a recursão encerra voltando "cba"
		else {
			return (texto.substring (texto.length()- 1)) + inverText (texto.substring (0, texto.length()- 1));
		}
	}
}
