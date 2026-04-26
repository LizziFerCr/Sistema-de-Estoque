package ui;

import java.util.Scanner;
import service.Estoque;
import util.FormatarRelatorio;
import util.GeradorCodigo;
import model.Produto;
import model.ProdutoAlimenticio;
import model.ProdutoEletronico;
import model.ProdutoVestiario;

public class MenuConsole {
    
    private Scanner scanner;
    private Estoque estoque;

    public MenuConsole(Estoque estoque) {
        this.estoque = estoque;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcao = -1;
        
        while (opcao != 0) {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (opcao) {
                case 1: cadastrarProduto(); break;
                case 2: listarProdutos(); break;
                case 3: buscarProduto(); break;
                case 4: registrarEntrada(); break;
                case 5: registrarSaida(); break;
                case 6: exibirRelatorio(); break;
                case 0: System.out.println("Encerrando o sistema..."); break;
                default: System.out.println("Opção inválida, tente novamente.");
            }
        }
    }

    private void exibirMenu() {
        System.out.println("\n--- CONTROLE DE ESTOQUE ---");
        System.out.println("1. Cadastrar Produto");
        System.out.println("2. Listar Itens");
        System.out.println("3. Buscar por Código");
        System.out.println("4. Entrada no Estoque");
        System.out.println("5. Saída no Estoque");
        System.out.println("6. Relatório Geral");
        System.out.println("0. Sair");
    }

    private void cadastrarProduto() {
        System.out.println("\nQual tipo de produto?");
        System.out.println("1. Alimentício | 2. Eletrônico | 3. Vestuário");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Quantidade Inicial: ");
        int qtd = scanner.nextInt();
        System.out.print("Preço: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();

        Produto p = null;

        if (tipo == 1) {
            String cod = GeradorCodigo.gerarCodigo("ALI");
            System.out.print("Data de Validade (dd/mm/aaaa): ");
            String validade = scanner.nextLine();
            p = new ProdutoAlimenticio(cod, nome, qtd, preco, validade);
        } else if (tipo == 2) {
            String cod = GeradorCodigo.gerarCodigo("ELE");
            System.out.print("Garantia (meses): ");
            int garantia = scanner.nextInt();
            scanner.nextLine();
            p = new ProdutoEletronico(cod, nome, qtd, preco, garantia);
        } else if (tipo == 3) {
            String cod = GeradorCodigo.gerarCodigo("VES");
            System.out.print("Tamanho: ");
            String tamanho = scanner.nextLine();
            System.out.print("Material: ");
            String material = scanner.nextLine();
            p = new ProdutoVestiario(cod, nome, qtd, preco, tamanho, material);
        }

        if (p != null && estoque.cadastrarProduto(p)) {
            System.out.println("Sucesso! Código do produto: " + p.getCodigo());
        } else {
            System.out.println("Erro ao cadastrar.");
        }
    }

    private void listarProdutos() {
        System.out.println("\nITENS EM ESTOQUE:");
        for (Produto p : estoque.listarProdutos()) {
           System.out.println(p.exibirDetalhes());
        }
    }

    private void buscarProduto() {
        System.out.print("\nDigite o código: ");
        String cod = scanner.nextLine();
        Produto p = estoque.buscarProdutoPorCodigo(cod);
        
        if (p != null) {
            System.out.println(p.exibirDetalhes());
        } else {
            System.out.println("Produto não encontrado.");
        }
    }
    
    private void registrarEntrada() {
        System.out.print("\nCódigo do item: ");
        String cod = scanner.nextLine();
        System.out.print("Quantidade para adicionar: ");
        int qtd = scanner.nextInt();
        
        if (estoque.registrarEntrada(cod, qtd)) {
        		System.out.println("Estoque atualizado!");
        } else {
        		System.out.println("Falha na operação (verifique o código).");
        }
    }

    private void registrarSaida() {
        System.out.print("\nCódigo do item: ");
        String cod = scanner.nextLine();
        System.out.print("Quantidade para retirar: ");
        int qtd = scanner.nextInt();
        
        if (estoque.registrarSaida(cod, qtd)) {
            System.out.println("Saída realizada!");
        } else {
            System.out.println("Não foi possível (estoque insuficiente ou código inválido).");
        }
    }

    private void exibirRelatorio() {
        String textoRelatorio = FormatarRelatorio.formatarRelatorioEstoque(estoque.listarProdutos());
        System.out.println(textoRelatorio);
    }

}