import java.math.BigDecimal;

public class Produto {
    private final int id;
    private String nome;
    private BigDecimal preco;
    private int quantidade;

    public Produto(int id, String nome, BigDecimal preco, int quantidade) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID deve ser maior que zero.");
        }

        setNome(nome);
        setPreco(preco);
        setQuantidade(quantidade);

        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero.");
        }
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa.");
        }
        this.quantidade = quantidade;
    }

    public BigDecimal calcularValorTotalEmEstoque() {
        return preco.multiply(BigDecimal.valueOf(quantidade));
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nome: " + nome +
                " | Preço: R$ " + preco +
                " | Quantidade: " + quantidade;
    }
}