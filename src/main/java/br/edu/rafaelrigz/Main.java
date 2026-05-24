package br.edu.rafaelrigz;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    // Scanner global para leitura do teclado
    private static Scanner scanner = new Scanner(System.in);

    // Método auxiliar — lê um double com validação e exceção personalizada
    public static double lerDouble(String campo) {
        try {
            System.out.print(campo + ": ");
            double valor = scanner.nextDouble();
            if (valor <= 0) {
                throw new EntradaInvalidaException(campo + " deve ser positivo!");
            }
            return valor;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // limpa o buffer
            throw new EntradaInvalidaException("Digite apenas números para " + campo);
        }
    }

    // Método auxiliar — lê um inteiro com validação e exceção personalizada
    public static int lerInt(String campo) {
        try {
            System.out.print(campo + ": ");
            int valor = scanner.nextInt();
            if (valor <= 0) {
                throw new EntradaInvalidaException(campo + " deve ser positivo!");
            }
            return valor;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            throw new EntradaInvalidaException("Digite apenas números para " + campo);
        }
    }

    // Método auxiliar — lê uma string
    public static String lerString(String campo) {
        System.out.print(campo + ": ");
        return scanner.nextLine();
    }

    public static void main(String[] args) {

        SistemaIMC sistema = new SistemaIMC();
        Pessoa pessoaAtual = null;       // guarda a última pessoa cadastrada
        boolean temCadastro = false;     // controla se já existe alguém cadastrado
        int opcao = -1;

        System.out.println("========================================");
        System.out.println("   CALCULADORA DE IMC — CLI");
        System.out.println("   Desenvolvido por Rafael de Morais");
        System.out.println("========================================");

        // Loop do menu — roda até o usuário digitar 0
        while (opcao != 0) {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("[1] Cadastrar Pessoa comum");
            System.out.println("[2] Cadastrar Atleta");
            System.out.println("[3] Calcular e exibir IMC");
            System.out.println("[4] Exibir histórico de cálculos");
            System.out.println("[0] Encerrar o sistema");
            System.out.println("==========================");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // limpa o buffer após nextInt

                switch (opcao) {

                    case 1: // Cadastrar Pessoa comum
                        try {
                            System.out.println("\n--- Cadastro de Pessoa ---");
                            String nome = lerString("Nome");
                            int idade = lerInt("Idade");
                            scanner.nextLine(); // limpa buffer
                            double peso = lerDouble("Peso (kg)");
                            double altura = lerDouble("Altura (m)");

                            pessoaAtual = new Pessoa(nome, idade, peso, altura);
                            temCadastro = true;

                            System.out.println("\nCadastro realizado com sucesso!");
                            System.out.println(pessoaAtual.exibirPerfil());
                        } catch (EntradaInvalidaException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    case 2: // Cadastrar Atleta
                        try {
                            System.out.println("\n--- Cadastro de Atleta ---");
                            String nomeAtleta = lerString("Nome");
                            int idadeAtleta = lerInt("Idade");
                            scanner.nextLine();
                            double pesoAtleta = lerDouble("Peso (kg)");
                            double alturaAtleta = lerDouble("Altura (m)");
                            scanner.nextLine();
                            String modalidade = lerString("Modalidade esportiva");

                            pessoaAtual = new Atleta(nomeAtleta, idadeAtleta, pesoAtleta, alturaAtleta, modalidade);
                            temCadastro = true;

                            System.out.println("\nCadastro realizado com sucesso!");
                            System.out.println(pessoaAtual.exibirPerfil());
                        } catch (EntradaInvalidaException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    case 3: // Calcular e exibir IMC
                        if (!temCadastro) {
                            System.out.println("Nenhuma pessoa cadastrada! Cadastre primeiro.");
                        } else {
                            // Demonstra uso da recursão para calcular altura²
                            double alturaQuadrado = CalculadoraRecursiva.potencia(pessoaAtual.getAltura(), 2);
                            System.out.println("\nAltura² (via recursão): " + CalculadoraRecursiva.arredondar(alturaQuadrado));

                            CalculadoraRecursiva.exibirSeparador();
                            sistema.processar(pessoaAtual);
                            CalculadoraRecursiva.exibirSeparador();
                        }
                        break;

                    case 4: // Exibir histórico
                        sistema.exibirHistorico();
                        break;

                    case 0: // Sair
                        System.out.println("\nEncerrando o sistema. Até mais!");
                        break;

                    default:
                        System.out.println("Opção inválida! Escolha de 0 a 4.");
                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite um número válido para a opção!");
                scanner.nextLine();
                opcao = -1;
            }
        }

        scanner.close();
    }
}