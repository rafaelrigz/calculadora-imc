package br.edu.rafaelrigz;

public interface CalculadoraIMC {

    // Método que recebe peso e altura e retorna o valor do IMC
    double calcularIMC(double peso, double altura);

    // Método que recebe o IMC e retorna a classificação em texto
    String classificarIMC(double imc);
}
