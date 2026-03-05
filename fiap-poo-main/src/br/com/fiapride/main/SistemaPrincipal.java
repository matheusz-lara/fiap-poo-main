package br.com.fiapride.main;

import br.com.fiapride.model.Mouse;

public class SistemaPrincipal {

	public static void main(String[] args) {
		Mouse mouse1 = new Mouse();
		Mouse mouse2 = new Mouse();
		mouse1.mexerCursor(1, "USB",420, 640, 0, 0);
		mouse1.mexerCursor(1, "USB",100, 240, 0, 0);
		mouse2.mexerCursor(2,"",200, 320, 100, 20);
		mouse1.clicar(true,"USB");
		mouse2.clicar(true,"");
		mouse1.alterarDpi(1, 2);
		 } 
	}



