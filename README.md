# 🎮 Ecommerce Jogos - Projeto Final Bloco 01

Um sistema de e-commerce baseado em console para gerenciamento de produtos do nicho de jogos, desenvolvido como projeto final do Bloco 01 do curso de Java Developer. O sistema simula um CRUD completo (Criar, Ler, Atualizar e Deletar) utilizando conceitos avançados de Programação Orientada a Objetos (POO) e persistência em memória.

---

## 🚀 Funcionalidades do Sistema

O sistema conta com um menu interativo e robusto, tratando erros de entrada de dados e oferecendo as seguintes opções:

1. **Listar todos os Produtos:** Exibe todos os itens cadastrados no formato de cards alinhados.
2. **Listar Produto pelo ID:** Busca detalhada de um item específico por meio de seu identificador único.
3. **Cadastrar Produto:** Permite a inserção de novos produtos, gerando o ID de forma automática e incremental. O usuário pode escolher entre duas categorias:
   * **Jogo Digital:** Exige a definição da plataforma (Steam, PSN, Xbox, PC, etc.).
   * **Gift Card:** Exige a definição do valor de crédito que o cartão injeta na conta.
4. **Atualizar Produto:** Permite alterar os dados de um produto existente. Possui a funcionalidade de **alteração parcial** (pressionar `ENTER` mantém o valor atual sem a necessidade de redigitar tudo).
5. **Deletar Produto:** Remove permanentemente um produto da lista por meio do seu ID.
6. **Sair:** Finaliza a execução da aplicação de forma segura.

---

## 🛠️ Tecnologias e Conceitos Aplicados

* **Java SE (Versão 17+)**
* **Programação Orientada a Objetos (POO):**
  * **Abstração & Herança:** Classe abstrata mãe `Produto` estendida pelas classes filhas `JogoDigital` e `GiftCard`.
  * **Encapsulamento:** Atributos privados controlados via métodos getters e setters específicos.
  * **Polimorfismo:** Sobrescrita do método `visualizar()` para renderizar dados dinâmicos com base no tipo de objeto.
* **Java Collections:** Uso de `List` e `ArrayList` para manipulação de dados em memória.
* **Java Optional:** Implementação de `Optional<Produto>` nos métodos de busca para evitar o erro `NullPointerException` e adotar um paradigma mais funcional.
* **Estrutura de Arquitetura:** Divisão clara de responsabilidades por meio de pacotes:
  * `ecommerce_jogos` (Visão / Menu de Console)
  * `ecommerce_jogos.model` (Classes de Domínio/Dados)
  * `ecommerce_jogos.repository` (Interface / Contrato do CRUD)
  * `ecommerce_jogos.controller` (Lógica de Negócio / Controle das Coleções)

---

## 📦 Estrutura de Pastas

```text
src/
└── ecommerce_jogos/
    ├── Menu.java                    # Interface principal via console
    ├── controller/
    │   └── EcommerceJogosController.java # Gerenciamento do CRUD e ArrayList
    ├── model/
    │   ├── Produto.java             # Classe Abstrata Mãe
    │   ├── JogoDigital.java         # Classe Filha (Atributo: plataforma)
    │   └── GiftCard.java            # Classe Filha (Atributo: credito)
    └── repository/
        └── EcommerceRepository.java # Interface com as assinaturas do CRUD
