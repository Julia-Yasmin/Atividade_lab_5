package Questao4;

public class Investidor implements InvestidorObserver {
    private String nome;
    private double limiteMinimo;
    private double limiteMaximo;
    private AcaoBroker broker;

    public Investidor(String nome, double limiteMinimo, double limiteMaximo, AcaoBroker broker) {
        this.nome = nome;
        this.limiteMinimo = limiteMinimo;
        this.limiteMaximo = limiteMaximo;
        this.broker = broker;
    }

    public void atualizar(Acao acao, double precoAtual) {
        System.out.println("Investidor " + nome + " notificado: " + acao.getNome() + " mudou para R$" + precoAtual);

        if (precoAtual >= limiteMaximo) {
            broker.vender(acao, this);
        }
    }

    public String getNome() {
        return nome;
    }
}