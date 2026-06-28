package Questao1;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoCompras {

    private PagamentoStrategy pagamentoStrategy;
    private FreteStrategy freteStrategy;
    private List<Item> itens = new ArrayList<>();

    public CarrinhoCompras(PagamentoStrategy pagamentoStrategy, FreteStrategy freteStrategy){
        this.pagamentoStrategy = pagamentoStrategy;
        this.freteStrategy = freteStrategy;
    }

    public void adicionarItem(Item item){
        itens.add(item);
    }

    public void removerItem(Item item){
        itens.remove(item);
    }

    public double calcularTotal(){
        double total = 0.0;
        for(Item item : itens){
            total += item.getPreco();
        }
        return total;
    }

    public void realizarPagamento(double total){
        pagamentoStrategy.pagar(total);
    }

    public double calcularFrete(double tamanho){
        double valorTotal = calcularTotal();
        return freteStrategy.calcularFrete(tamanho, valorTotal);
    }
}