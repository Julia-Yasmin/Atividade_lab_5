package Questao1;

public class Sedex implements FreteStrategy {
    public double calcularFrete(double tamanho, double valor){
        return tamanho* 25.0;
    }

}
