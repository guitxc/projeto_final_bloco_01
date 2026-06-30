package ecommerce_jogos.model;

public class GiftCard extends Produto{
	
	private double credito;
	
	public GiftCard(int id, String nome, double preco, int tipo, double credito) {
		super(id, nome, preco, tipo);
		this.credito = credito;
	}

	public double getCredito() {
		return credito;
	}

	public void setCredito(double credito) {
		this.credito = credito;
	}
	
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf("| Crédito:          R$ %-32.2f|%n", this.credito);
		System.out.println("+-----------------------------------------------------+");
	}
}
