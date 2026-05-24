package br.edu.rafaelrigz;

public abstract class PessoaBase {

    // Atributos protected — acessíveis pelas subclasses
    protected String nome;
    protected int idade;

    // Construtor que recebe nome e idade
    public PessoaBase(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Método abstrato — cada subclasse DEVE implementar do seu jeito
    public abstract String exibirPerfil();

    // Getters concretos — herdados por todas as subclasses
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}