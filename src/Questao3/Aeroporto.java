package Questao3;

public class Aeroporto implements OrgaoObserver {

    public void atualizar(double temperatura, double umidade, double vento) {
        System.out.println("Aeroporto de Uberlândia informa velocidade do vento: " + vento + " km/h");

        if (vento > 50.0) {
            System.out.println("Alerta de rajadas de vento fortes");
        }
        System.out.println("----------------------------------------");
    }
}