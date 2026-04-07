import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaProdutos sistema = new SistemaProdutos();
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro(scanner, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarProduto(scanner, sistema);
                    break;

                case 2:
                    sistema.listarProdutos();
                    break;

                case 3:
                    buscarProduto(scanner, sistema);
                    break;

                case 4:
                    atualizarPreco(scanner, sistema);
                    break;

                case 5:
                    atualizarQuantidade(scanner, sistema);
                    break;

                case 6:
                    removerProduto(scanner, sistema);
                    break;

                case 7:
                    mostrarProdutoMaisCaro(sistema);
                    break;

                case 8:
                    mostrarProdutoMaisBarato(sistema);
                    break;

                case 9:
                    mostrarValorTotal(sistema);
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

            System.out.println();
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("===== SISTEMA DE PRODUTOS =====");
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar produtos");
        System.out.println("3 - Buscar produto pelo nome");
        System.out.println("4 - Atualizar preço");
        System.out.println("5 - Atualizar quantidade");
        System.out.println("6 - Remover produto");
        System.out.println("7 - Mostrar produto mais caro");
        System.out.println("8 - Mostrar produto mais barato");
        System.out.println("9 - Mostrar valor total dos produtos");
        System.out.println("0 - Sair");
    }

    private static void cadastrarProduto(Scanner scanner, SistemaProdutos sistema) {
        int id = lerInteiro(scanner, "Digite o ID do produto: ");
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();
        BigDecimal preco = lerBigDecimal(scanner, "Digite o preço do produto: ");
        int quantidade = lerInteiro(scanner, "Digite a quantidade do produto: ");

        sistema.cadastrarProduto(id, nome, preco, quantidade);
    }

    private static void buscarProduto(Scanner scanner, SistemaProdutos sistema) {
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();

        Produto produto = sistema.buscarPorNome(nome);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
        } else {
            System.out.println("Produto encontrado:");
            System.out.println(produto);
        }
    }

    private static void atualizarPreco(Scanner scanner, SistemaProdutos sistema) {
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();
        BigDecimal novoPreco = lerBigDecimal(scanner, "Digite o novo preço: ");

        sistema.atualizarPreco(nome, novoPreco);
    }

    private static void atualizarQuantidade(Scanner scanner, SistemaProdutos sistema) {
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();
        int novaQuantidade = lerInteiro(scanner, "Digite a nova quantidade: ");

        sistema.atualizarQuantidade(nome, novaQuantidade);
    }

    private static void removerProduto(Scanner scanner, SistemaProdutos sistema) {
        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();

        sistema.removerProduto(nome);
    }

    private static void mostrarProdutoMaisCaro(SistemaProdutos sistema) {
        Produto produto = sistema.obterProdutoMaisCaro();

        if (produto == null) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            System.out.println("Produto mais caro:");
            System.out.println(produto);
        }
    }

    private static void mostrarProdutoMaisBarato(SistemaProdutos sistema) {
        Produto produto = sistema.obterProdutoMaisBarato();

        if (produto == null) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            System.out.println("Produto mais barato:");
            System.out.println(produto);
        }
    }

    private static void mostrarValorTotal(SistemaProdutos sistema) {
        if (sistema.estaVazio()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        System.out.println("Valor total dos produtos em estoque: R$ " + sistema.calcularValorTotalDosProdutos());
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static BigDecimal lerBigDecimal(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().replace(",", ".");

            try {
                return new BigDecimal(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor decimal válido.");
            }
        }
    }
}