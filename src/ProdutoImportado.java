public class ProdutoImportado extends Produto{
    private double taxaAlfandegaria;

    public ProdutoImportado(String nome, double preco, double taxaAlfandegaria) {
        super(nome, preco);
        this.taxaAlfandegaria = taxaAlfandegaria;
    }

    @Override
    public double calcularPrecoFinal() {
        return preco + (preco * taxaAlfandegaria);
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Produto produto = (Produto) obj;
        return Double.compare(produto.preco, preco) == 0 && nome.equals(produto.nome);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(nome, preco);
    }
}
