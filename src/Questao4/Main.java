package Questao4;

public class Main {
    public static void main(String[] args) {
        AcaoBroker broker = new AcaoBroker("XP");
        Investidor carlos = new Investidor("Carlos", 10.0, 50.0, broker);

        Acao petr4 = new Acao("Petra", 30.0);
        petr4.registrarObserver(carlos);

        petr4.setPreco(55.0);
    }
}