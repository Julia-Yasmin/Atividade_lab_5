package Questao3;

public interface Sujeito {
    void registrarObserver(OrgaoObserver observer);
    void removerObserver(OrgaoObserver observer);
    void notificarObservers();
}
