package ecommerce_jogos.model;

public abstract class Produto {
	
	private int id;
	private String nome;
	private double preco;
	private int tipo; // 1 - Jogo 2 - Gift Card
	
	public Produto(int id, String nome, double preco, int tipo) {
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.tipo = tipo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getTipo() {
		return tipo;
	}

	public void setTipo(int tipo) {
		this.tipo = tipo;
	}
	
	public void visualizar() {
		
		String tipo = "";
		
		switch(this.tipo) {
			case 1:
				tipo = "Jogo Digital";
			break;
			case 2: 
				tipo = "Gift Card";
			break;
		}

		System.out.println("\n+-----------------------------------------------------+");
		System.out.println("|                   DADOS DO PRODUTO                  |");
		System.out.println("+-----------------------------------------------------+");
		System.out.printf("| ID do Produto:   %-35d|%n", this.id);
		System.out.printf("| Nome:             %-35s|%n", this.nome);
		System.out.printf("| Tipo:             %-35s|%n", tipo);
		System.out.printf("| Preço:            R$ %-32.2f|%n", this.preco);
		System.out.println("+-----------------------------------------------------+");
	}
}
