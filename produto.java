public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEstoque;

    public Produto() {}

    // getters e setters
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

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        if (quantidadeEstoque >= 0) { // corrigido
            this.quantidadeEstoque = quantidadeEstoque;
        } else {
            System.out.println("Erro: a quantidade em estoque não pode ser negativa.");
        }
    }

    public double calcularValorTotal() {
        return preco * quantidadeEstoque;
    }

    public double calcularValorTotal(int quantidadeAdicional) {
        return preco * quantidadeAdicional;
    }

    public void exibirDados() {
        System.out.println("Nome do produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidadeEstoque);
        System.out.println("Valor total em estoque: R$ " + calcularValorTotal());
        System.out.println("------------------------------");
    }
}