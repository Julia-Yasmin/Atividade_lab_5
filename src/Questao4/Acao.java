package Questao4;

import java.util.ArrayList;
import java.util.List;

public class Acao implements Sujeito {
    private String nome;
    private double preco;
    private List<InvestidorObserver> investidores = new ArrayList<>();

    public Acao(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public void registrarObserver(InvestidorObserver observer) {
        investidores.add(observer);
    }

    @Override
    public void removerObserver(InvestidorObserver observer) {
        investidores.remove(observer);
    }

    @Override
    public void notificarObservers() {
        for (InvestidorObserver observer : investidores) {
            observer.atualizar(this, preco);
        }
    }

    public void setPreco(double novoPreco) {
        this.preco = novoPreco;
        notificarObservers();
    }

    public String getNome() {
        return nome;
    }
}