package Questao3;

public class Main {
    public static void main(String[] args) {
        Cet cet = new Cet();

        cet.registrarObserver(new Prefeitura());
        cet.registrarObserver(new Aeroporto());

        cet.setMedicoes(25.0, 20.0, 60.0);
    }
}