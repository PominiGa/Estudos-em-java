import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SistemaProdutos {
    private final List<Produto> produtos = new ArrayList<>();

    public boolean cadastrarProduto(int id, String nome, BigDecimal preco, int quantidade) {
        if (buscarPorId(id) != null) {
            System.out.println("Já existe um produto com esse ID.");
            return false;
        }

        try {
            Produto produto = new Produto(id, nome, preco, quantidade);
            produtos.add(produto);
            System.out.println("Produto cadastrado com sucesso.");
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
            return false;
        }
    }

    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        System.out.println("\n--- LISTA DE PRODUTOS ---");
        for (Produto produto : produtos) {
            System.out.println(produto);
        }
    }

    public Produto buscarPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return null;
        }

        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nome.trim())) {
                return produto;
            }
        }

        return null;
    }

    public boolean atualizarPreco(String nome, BigDecimal novoPreco) {
        Produto produto = buscarPorNome(nome);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return false;
        }

        try {
            produto.setPreco(novoPreco);
            System.out.println("Preço atualizado com sucesso.");
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao atualizar preço: " + e.getMessage());
            return false;
        }
    }

    public boolean atualizarQuantidade(String nome, int novaQuantidade) {
        Produto produto = buscarPorNome(nome);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return false;
        }

        try {
            produto.setQuantidade(novaQuantidade);
            System.out.println("Quantidade atualizada com sucesso.");
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao atualizar quantidade: " + e.getMessage());
            return false;
        }
    }

    public boolean removerProduto(String nome) {
        Produto produto = buscarPorNome(nome);

        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return false;
        }

        produtos.remove(produto);
        System.out.println("Produto removido com sucesso.");
        return true;
    }

    public Produto obterProdutoMaisCaro() {
        if (produtos.isEmpty()) {
            return null;
        }

        Produto maisCaro = produtos.get(0);

        for (Produto produto : produtos) {
            if (produto.getPreco().compareTo(maisCaro.getPreco()) > 0) {
                maisCaro = produto;
            }
        }

        return maisCaro;
    }

    public Produto obterProdutoMaisBarato() {
        if (produtos.isEmpty()) {
            return null;
        }

        Produto maisBarato = produtos.get(0);

        for (Produto produto : produtos) {
            if (produto.getPreco().compareTo(maisBarato.getPreco()) < 0) {
                maisBarato = produto;
            }
        }

        return maisBarato;
    }

    public BigDecimal calcularValorTotalDosProdutos() {
        BigDecimal total = BigDecimal.ZERO;

        for (Produto produto : produtos) {
            total = total.add(produto.calcularValorTotalEmEstoque());
        }

        return total;
    }

    public boolean estaVazio() {
        return produtos.isEmpty();
    }

    private Produto buscarPorId(int id) {
        for (Produto produto : produtos) {
            if (produto.getId() == id) {
                return produto;
            }
        }
        return null;
    }
}