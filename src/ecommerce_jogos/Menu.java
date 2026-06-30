package ecommerce_jogos;

import java.util.InputMismatchException;
import java.util.Scanner;

import ecommerce_jogos.controller.EcommerceJogosController;
import ecommerce_jogos.model.GiftCard;
import ecommerce_jogos.model.JogoDigital;

public class Menu {
	private static final Scanner sc = new Scanner(System.in);
	private static final EcommerceJogosController produto = new EcommerceJogosController();

	public static void main(String[] args) {
		int opcao;
		
		produto.cadastrar(new JogoDigital(produto.gerarId(), "GTA VI", 449.99, 1, "PS5"));
		produto.cadastrar(new GiftCard(produto.gerarId(), "Cartão Steam", 99.00, 2, 100.00));
		
 		while (true) {
			System.out.println("+--------------------------------------------------+");
			System.out.println("|                Ecommerce - Jogos                 |");
			System.out.println("+--------------------------------------------------+");
			System.out.println("|                                                  |");
			System.out.println("|            1 - Listar todos os Produtos          |");
			System.out.println("|            2 - Listar Produto pelo ID            |");
			System.out.println("|            3 - Cadastrar Produto                 |");
			System.out.println("|            4 - Atualizar Produto                 |");
			System.out.println("|            5 - Deletar Produto                   |");
			System.out.println("|            0 - Sair                              |");
			System.out.println("|                                                  |");
			System.out.println("+--------------------------------------------------+");
			System.out.println("|            Escolha a Opção desejada:             |");
			System.out.println("+--------------------------------------------------+");
		
			try {
	           	opcao = sc.nextInt();
	           	sc.nextLine();
	        } catch (InputMismatchException e) {
	           	opcao = -1;
	           	System.out.println("Digite um número inteiro entre 0 e 6. ");
            	sc.nextLine();
	        }
			if (opcao == 0) {
				sobre();
				sc.close();
                System.exit(0);
			}
			
			switch (opcao) {
				case 1:
					System.out.println("\nListar todos os Produtos");
					produto.listarTudo();
					keyPress();
					break;
				case 2:
					System.out.println("\nListar Produto pelo ID");
					menuBuscarPorId();
					keyPress();
					break;
				case 3:
					System.out.println("\nCadastrar Produto");
					menuCadastrar();
					keyPress();
					break;
				case 4:
					System.out.println("\nAtualizar Produto");
					menuAtualizar();
					keyPress();
					break;
				case 5:
					System.out.println("\nDeletar Produto");
					menuDeletar();
					keyPress();
					break;
				default:
					System.out.println("Opção Invalida");
					keyPress();
                    break;
			}

		}

	}private static void menuBuscarPorId() {
		System.out.print("Digite o ID do produto: ");
		int id = sc.nextInt();
		sc.nextLine();
		produto.listarPorId(id);
	}

	private static void menuCadastrar() {
		System.out.print("Digite o Nome do Produto: ");
		String nome = sc.nextLine();
		
		System.out.print("Digite o Preço: R$ ");
		double preco = sc.nextDouble();
		
		int tipo;
		do {
			System.out.print("Digite o Tipo (1-Jogo Digital ou 2-Gift Card): ");
			tipo = sc.nextInt();
			sc.nextLine();
		} while (tipo < 1 || tipo > 2);
		
		int novoId = produto.gerarId();
		
		if (tipo == 1) {
			System.out.print("Digite a Plataforma (Steam, PSN, Xbox, PC): ");
			String plataforma = sc.nextLine();
			produto.cadastrar(new JogoDigital(novoId, nome, preco, tipo, plataforma));
		} else {
			System.out.print("Digite o Valor do Crédito: R$ ");
			double credito = sc.nextDouble();
			sc.nextLine();
			produto.cadastrar(new GiftCard(novoId, nome, preco, tipo, credito));
		}
	}

		private static void menuAtualizar() {
			System.out.print("Digite o ID do produto que deseja atualizar: ");
			int id = sc.nextInt();
			sc.nextLine();
			
			var buscaProduto = produto.buscarNaCollection(id);
			
			if (buscaProduto.isPresent()) {
				
				String nome = buscaProduto.get().getNome();
				double preco = buscaProduto.get().getPreco();
				int tipo = buscaProduto.get().getTipo();
				
				
				System.out.printf("Nome atual: %s"
						+ "%nDigite o novo nome (Pressione ENTER para manter o valor atual): ", nome);
				String entrada = sc.nextLine();
				
				nome = entrada.isEmpty() ? nome : entrada;
				
				
				System.out.printf("Preço atual: %.2f"
						+ "%nDigite o novo preço (Pressione ENTER para manter o valor atual): ", preco);
				entrada = sc.nextLine();
				
				preco = entrada.isEmpty() ? preco : Double.parseDouble(entrada.replace(",", "."));
				
				
				switch(tipo) {
					case 1 -> {
						JogoDigital jogoDigital = (JogoDigital) buscaProduto.get();
						String plataforma = jogoDigital.getPlataforma();
						
						
						System.out.printf("Plataforma atual: %s"
								+ "%nDigite a nova plataforma (Pressione ENTER para manter o valor atual): ", plataforma);
						entrada = sc.nextLine();
						
						plataforma = entrada.isEmpty() ? plataforma : entrada;
						
						
						produto.atualizar(new JogoDigital(id, nome, preco, tipo, plataforma));
					}
					case 2 -> {
						GiftCard giftCard = (GiftCard) buscaProduto.get();
						double credito = giftCard.getCredito();
						
						
						System.out.printf("Crédito atual: %.2f"
								+ "%nDigite o novo valor de crédito (Pressione ENTER para manter o valor atual): ", credito);
						entrada = sc.nextLine();
						
						credito = entrada.isEmpty() ? credito : Double.parseDouble(entrada.replace(",", "."));
						
						
						produto.atualizar(new GiftCard(id, nome, preco, tipo, credito));
					}
					default -> System.out.println("\nTipo de produto inválido!");
				}
				
			} else {
				System.out.printf("\nO produto com o id %d não foi encontrado!%n", id);
			}
		}

	private static void menuDeletar() {
		System.out.print("Digite o ID do produto que deseja excluir: ");
		int id = sc.nextInt();
		sc.nextLine();
		produto.deletar(id);
	}
	
	
	public static void sobre() {
	        System.out.println("\n+-------------------------------------------------------+");
	        System.out.println("|               Projeto Desenvolvido por:               |");
	        System.out.println("+-------------------------------------------------------+");
	        System.out.println("|  Guilherme Sandoli                                    |");
	        System.out.println("|  github.com/guitxc/projeto_final_bloco_01             |");
	        System.out.println("+-------------------------------------------------------+");
	}
	 public static void keyPress() {
			System.out.println("\n\nPressione Enter para continuar...");
			sc.nextLine();
	}
}
