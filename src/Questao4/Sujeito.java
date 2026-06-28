package Questao4;

public interface Sujeito {
    void registrarObserver(InvestidorObserver observer);
    void removerObserver(InvestidorObserver observer);
    void notificarObservers();
}