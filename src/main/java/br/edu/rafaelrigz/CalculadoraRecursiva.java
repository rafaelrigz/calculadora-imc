package br.edu.rafaelrigz;

public class CalculadoraRecursiva {

    // Método recursivo — calcula base elevada ao expoente SEM usar Math.pow()
    public static double potencia(double base, int exp) {
        if (exp == 0) {
            return 1;  // caso-base: qualquer número elevado a 0 é 1
        }
        return base * potencia(base, exp - 1);  // passo recursivo
    }

    // Método simples — arredonda o IMC para 2 casas decimais
    public static String arredondar(double imc) {
        return String.format("%.2f", imc);
    }

    // Método simples — exibe uma linha separadora no console
    public static void exibirSeparador() {
        System.out.println("========================================");
    }
}