package br.edu.rafaelrigz;

public class SistemaIMC {

    // Composição — SistemaIMC TEM-UM Historico (não herda dele)
    private Historico historico = new Historico();

    // Processa uma pessoa: calcula IMC, classifica e registra no histórico
    public void processar(Pessoa pessoa) {
        double imc = pessoa.calcularIMC(pessoa.getPeso(), pessoa.getAltura());
        String classe = pessoa.classificarIMC(imc);  // polimorfismo acontece aqui!
        String linha = pessoa.getNome() + " → IMC: " +
                       String.format("%.2f", imc) + " (" + classe + ")";
        historico.adicionar(linha);
        System.out.println(linha);
    }

    // Delega a exibição do histórico para o objeto Historico
    public void exibirHistorico() {
        historico.exibir();
    }
}