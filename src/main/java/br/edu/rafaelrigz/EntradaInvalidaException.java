package br.edu.rafaelrigz;

public class EntradaInvalidaException extends RuntimeException {

    // Construtor que recebe a mensagem de erro e passa para a superclasse
    public EntradaInvalidaException(String mensagem) {
        super(mensagem);
    }
}