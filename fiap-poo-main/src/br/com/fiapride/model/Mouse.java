package br.com.fiapride.model;

public class Mouse {
	private int dpi;
	private String modoConexao;
	private boolean clique;
	private int eixoX;
	private int eixoY;
	
	public Mouse(int dpi, String modoConexao, int eixoX, int eixoY) {
		this.setEixoX(eixoX);
		this.setEixoY(eixoY);
		this.setDpi(dpi);
		this.setModoConexao(modoConexao);
		this.clique = false;	
	}

	public Mouse() {
		this.dpi = 1;
		this.modoConexao = "";
		this.eixoX = 0;
		this.eixoY = 0;
		this.clique = false;
	}

	// 3. Os métodos agora usam os atributos da própria classe (this)
	public int[] mexerCursor(int deltaX, int deltaY) {
		int[] coordenadas = {0, 0};
		
		if (this.modoConexao != null && !this.modoConexao.isBlank()) {
			// Atualiza a posição atual somando o movimento multiplicado pelo DPI
			this.eixoX += (this.dpi * deltaX);
			this.eixoY += (this.dpi * deltaY);
			coordenadas[0] = this.eixoX;
			coordenadas[1] = this.eixoY;

			System.out.println("Seu cursor está na posição: (" + this.eixoX + ";" + this.eixoY + ")");
			return coordenadas;
		} else {
			System.out.println("Seu mouse não está conectado! Conecte e tente novamente.");
		}
		
		return coordenadas;
	}

	public void clicar() {
		if (this.modoConexao != null && !this.modoConexao.isBlank()) {
			this.clique = true; // Registra o clique no estado do objeto
			System.out.println("Clicou!");
		} else {
			System.out.println("Seu mouse não está conectado! Conecte e tente novamente.");
		}
	}
	
	public void alterarDpi(int novoDpi) {
		this.setDpi(novoDpi);
		System.out.println("Novo DPI: " + this.dpi);
	}

	// Getters e Setters
	public int getDpi() { return dpi; }
	
	public void setDpi(int dpi) {
		if (dpi > 0) {
			this.dpi = dpi;
			System.out.println("DPI settado para: " + this.dpi);
		} else {
			System.out.println("DPI inválido");
		}
	}
	
	public String getModoConexao() {
		return modoConexao;
		}
	
	public void setModoConexao(String modoConexao) {
		this.modoConexao = modoConexao;
		}
	
	public boolean isClique() { 
		return clique;
		}
	public void setClique(boolean clique) {
		this.clique = clique; 
		}
	
	public int getEixoX() {
		return eixoX; 
	}
	public void setEixoX(int eixoX) { this.eixoX = eixoX; 
	}
	
	public int getEixoY() {
		return eixoY; 
	}
	public void setEixoY(int eixoY) {
		this.eixoY = eixoY;
		}
}