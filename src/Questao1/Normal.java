package Questao1;

public class Normal implements FreteStrategy{
    public double calcularFrete(double tamanho, double valor){
        return tamanho* 20.0;
    }
}
