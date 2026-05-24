package br.edu.rafaelrigz;

public class Pessoa extends PessoaBase implements CalculadoraIMC {

    // Atributos privados — encapsulamento
    private double peso;
    private double altura;
    private boolean ativo;

    // Construtor
    public Pessoa(String nome, int idade, double peso, double altura) {
        super(nome, idade);   // delega nome e idade para PessoaBase
        this.peso = peso;
        this.altura = altura;
        this.ativo = true;    // começa como ativo por padrão
    }

    // Getters — acesso controlado de leitura
    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }

    public boolean isAtivo() {
        return ativo;
    }

    // Setter com validação — protege contra dados inválidos
    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("Peso deve ser positivo!");
        }
        this.peso = peso;
    }

    // Implementação do método da interface — calcula o IMC
    @Override
    public double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    // Implementação do método da interface — classifica o IMC
    @Override
    public String classificarIMC(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25.0) {
            return "Peso normal";
        } else if (imc < 30.0) {
            return "Sobrepeso";
        } else if (imc < 35.0) {
            return "Obesidade grau I";
        } else if (imc < 40.0) {
            return "Obesidade grau II";
        } else {
            return "Obesidade grau III";
        }
    }

    // Implementação do método abstrato de PessoaBase
    @Override
    public String exibirPerfil() {
        return "Pessoa: " + nome + " | Idade: " + idade +
               " | Peso: " + peso + "kg | Altura: " + altura + "m";
    }
}