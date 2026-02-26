public class ProdutoLiquidacao extends Produto{
    private double descontoPorcentagem;

    public ProdutoLiquidacao(String nome, double preco, double descontoPorcentagem) {
        super(nome,preco);
        this.descontoPorcentagem = descontoPorcentagem;
    }

    @Override
    public double calcularPrecoFinal() {
        return preco - (preco * descontoPorcentagem);
    }

    public void setDescontoPorcentagem(double descontoPorcentagem) {
        this.descontoPorcentagem = descontoPorcentagem;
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
