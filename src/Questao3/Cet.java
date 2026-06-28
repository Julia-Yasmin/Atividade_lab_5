package Questao3;

import java.util.ArrayList;
import java.util.List;

public class Cet implements Sujeito {

    private List<OrgaoObserver> observers = new ArrayList<>();
    private double temperatura;
    private double umidade;
    private double vento;


    public void registrarObserver(OrgaoObserver observer) {
        observers.add(observer);
    }

    public void removerObserver(OrgaoObserver observer) {
        observers.remove(observer);
    }

    public void notificarObservers() {
        for (OrgaoObserver observer : observers) {
            observer.atualizar(temperatura, umidade, vento);
        }
    }

    public void setMedicoes(double temperatura, double umidade, double vento) {
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.vento = vento;
        notificarObservers();
    }
}