package br.com.fiapride.model;

import br.com.fiapride.main.SistemaPrincipal;

public class Mouse {
	public int dpi;
	public String modoConexao;
	public boolean clique;
	public int eixoX;
	public int eixoY;

	public int[] mexerCursor(int dpi, String modoConexao,int eixoX,int eixoY,int eixoXInicial, int eixoYInicial) {
		this.eixoX = eixoX;
		this.eixoY = eixoY;
		int[] coordenadas = {0,0};
		
		if (modoConexao != null && !modoConexao.isBlank()) {
			eixoX = dpi*(eixoXInicial + eixoX);
			eixoY = dpi*(eixoYInicial + eixoY);
			coordenadas[0] = eixoX;
			coordenadas[1] = eixoY;

			System.out.println("Seu cursor está na posição:" + "("+ eixoX + ";" + eixoY + ")");
			return coordenadas;
		}else {
			System.out.println("Seu mouse não está conectado! Conecte e tente novamente.");
			
		}return coordenadas;

	}
	public void clicar(boolean clique,String modoConexao) {
		if (modoConexao != null && !modoConexao.isBlank()) {
			System.out.println("clicou!");
		} else {
			System.out.println("Seu mouse não está conectado! Conecte e tente novamente.");
		}
	}
	
	public void alterarDpi(int dpi, int novoDpi) {
		this.dpi = dpi;
		if (novoDpi > 0) {
			dpi = novoDpi;
		System.out.println("Novo DPI:"+dpi);
		}
	}

}