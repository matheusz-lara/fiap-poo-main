package br.com.fiapride.main;

import br.com.fiapride.model.Mouse;

public class SistemaPrincipal {

	public static void main(String[] args) {
		
		// Criando o mouse1 com o construtor cheio
		Mouse mouse1 = new Mouse(1, "USB", 420, 640);
		
		// Criando o mouse2 com o construtor vazio (agora compila!)
		Mouse mouse2 = new Mouse();
		
		System.out.println("--- Testando Mouse 1 ---");
		mouse1.mexerCursor(10, 20); // Apenas diz o quanto ele moveu
		mouse1.clicar();
		mouse1.alterarDpi(2);
		
		System.out.println("\n--- Testando Mouse 2 ---");
		mouse2.mexerCursor(100, 20); // Vai falhar pois modoConexao é vazio ("")
		mouse2.clicar(); // Vai falhar pelo mesmo motivo
	} 
}