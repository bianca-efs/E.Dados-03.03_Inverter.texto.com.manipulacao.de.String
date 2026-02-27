package view;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import controller.Metodos;

public class Main {
	public static void main(String[] args) throws IOException {
		
		System.out.print ("Digite uma palavra para inverte-la: ");
		BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		String texto = br.readLine();
		String result = Metodos.inverText (texto);
		System.out.printf("%S ivertido, fica: %S", texto, result);
	}
}
