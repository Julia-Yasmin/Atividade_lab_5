package Questao1;

public class Main {
    public static void main(String[] args) {
        Item bala = new Item();
        bala.setPreco(15.0);

        PagamentoStrategy pixStrategy = new PixPagamento();
        FreteStrategy sedexStrategy = new Sedex();

        CarrinhoCompras carrinho = new CarrinhoCompras(pixStrategy, sedexStrategy);
        carrinho.adicionarItem(bala);

        double total = carrinho.calcularTotal();
        carrinho.realizarPagamento(total);

        double valorFrete = carrinho.calcularFrete(2.0);
        System.out.println("Valor do frete: " + valorFrete);
    }
}