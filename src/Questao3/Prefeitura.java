package Questao3;

public class Prefeitura implements OrgaoObserver {

    @Override
    public void atualizar(double temperatura, double umidade, double vento) {
        System.out.println("Defesa Civil de Uberlândia informa umidade do ar: ."+ umidade + "%");

        if (umidade < 30.0) {
            System.out.println("Alerta de baixa umidade do ar ");
        }
        System.out.println("----------------------------------------");
    }
}