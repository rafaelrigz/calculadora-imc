package br.edu.rafaelrigz;

public class Atleta extends Pessoa {

    // Atributo privado — modalidade esportiva
    private String modalidade;

    // Construtor com 5 parâmetros
    public Atleta(String nome, int idade, double peso, double altura, String modalidade) {
        super(nome, idade, peso, altura);  // delega os 4 primeiros para Pessoa
        this.modalidade = modalidade;
    }

    // Getter da modalidade
    public String getModalidade() {
        return modalidade;
    }

    // Polimorfismo — mesma assinatura, comportamento DIFERENTE de Pessoa
    @Override
    public String classificarIMC(double imc) {
        if (imc < 20.0) {
            return "Abaixo do ideal para atleta";
        } else if (imc < 27.0) {
            return "Ideal para atleta";
        } else {
            return "Acima do ideal para atleta";
        }
    }

    // Sobrescreve exibirPerfil() adicionando a modalidade
    @Override
    public String exibirPerfil() {
        return super.exibirPerfil() + " | Modalidade: " + modalidade;
    }
}