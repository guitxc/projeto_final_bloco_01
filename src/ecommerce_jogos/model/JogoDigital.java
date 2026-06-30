package ecommerce_jogos.model;

public class JogoDigital extends Produto{

	private String plataforma;
	
	public JogoDigital(int id, String nome, double preco, int tipo, String plataforma) {
		super(id, nome, preco, tipo);
		this.plataforma = plataforma;
	}
	
	public String getPlataforma() {
		return plataforma;
	}

	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}
	
	@Override
	public void visualizar() {
	    super.visualizar();
	    System.out.printf("| Plataforma:       %-35s|%n", this.plataforma);
	    System.out.println("+-----------------------------------------------------+");
	}

	
}
