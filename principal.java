public class Principal {

    public static void main(String[] args) {

        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        produto1.setNome("Caneta");
        produto1.setPreco(2.5);
        produto1.setQuantidadeEstoque(50);

        produto2.setNome("Caderno");
        produto2.setPreco(15.0);
        produto2.setQuantidadeEstoque(30);

        System.out.println("Produto 1: " + produto1.getNome() + " - R$ " + produto1.getPreco());

        produto1.exibirDados();
        produto2.exibirDados();

        System.out.println("Valor total do estoque do produto1: R$ " + produto1.calcularValorTotal());

        System.out.println("Valor total do produto1 com 10 unidades adicionais: R$ "
                + produto1.calcularValorTotal(10));

        produto2.setQuantidadeEstoque(-5);
    }
}