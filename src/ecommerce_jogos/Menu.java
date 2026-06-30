package ecommerce_jogos;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
	private static final Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int opcao;
		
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
					keyPress();
					break;
				case 2:
					System.out.println("\nListar Produto pelo ID");
					keyPress();
					break;
				case 3:
					System.out.println("\nCadastrar Produto");
					keyPress();
					break;
				case 4:
					System.out.println("\nAtualizar Produto");
					keyPress();
					break;
				case 5:
					System.out.println("\nDeletar Produto");
					keyPress();
					break;
				default:
					System.out.println("Opção Invalida");
					keyPress();
                    break;
			}

		}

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
