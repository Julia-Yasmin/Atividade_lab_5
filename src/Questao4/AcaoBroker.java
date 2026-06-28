package Questao4;

public class AcaoBroker {
    private String nome;

    public AcaoBroker(String nome) {
        this.nome = nome;
    }

    public void vender(Acao acao, Investidor investidor) {
        System.out.println("Broker " + nome + " VENDEU a acao " + acao.getNome() + " do investidor " + investidor.getNome() + " por atingir o limite maximo.");
    }
}