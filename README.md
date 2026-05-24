# Calculadora de IMC — CLI

Calculadora de Índice de Massa Corporal via linha de comando, desenvolvida como Sistematização da disciplina de Programação Orientada a Objetos (CEUB — 2026.1).

## Pré-requisitos

- Java 17 ou superior
- Maven 3.8 ou superior

## Como compilar

```bash
mvn clean package
```

## Como executar

```bash
java -jar target/calculadora-imc-1.0.0.jar
```

## Demonstração de uso
========================================
CALCULADORA DE IMC — CLI
Desenvolvido por Rafael de Morais
===== MENU PRINCIPAL =====
[1] Cadastrar Pessoa comum
[2] Cadastrar Atleta
[3] Calcular e exibir IMC
[4] Exibir histórico de cálculos
[0] Encerrar o sistema
Escolha uma opção: 1
--- Cadastro de Pessoa ---
Nome: Maria
Idade: 25
Peso (kg): 70.5
Altura (m): 1.75
Cadastro realizado com sucesso!
Pessoa: Maria | Idade: 25 | Peso: 70.5kg | Altura: 1.75m
Escolha uma opção: 3
Altura² (via recursão): 3.06
Maria → IMC: 23.02 (Peso normal)

## Estrutura do projeto

| Arquivo | Descrição |
|---------|-----------|
| `CalculadoraIMC.java` | Interface com contrato dos métodos de cálculo e classificação |
| `PessoaBase.java` | Classe abstrata com atributos base (nome, idade) |
| `Pessoa.java` | Herança + Encapsulamento + implementação da interface |
| `Atleta.java` | Herança multinível + Polimorfismo (faixas diferenciadas) |
| `Historico.java` | Componente de composição — armazena registros |
| `SistemaIMC.java` | Composição + orquestração do sistema |
| `CalculadoraRecursiva.java` | Função recursiva para cálculo de potência |
| `EntradaInvalidaException.java` | Exceção personalizada para entradas inválidas |
| `Main.java` | Ponto de entrada com menu CLI interativo |

## Conceitos de POO aplicados

- **Interface** — `CalculadoraIMC` define o contrato implementado por `Pessoa`
- **Classe Abstrata** — `PessoaBase` serve de molde com método abstrato `exibirPerfil()`
- **Herança** — `Pessoa` estende `PessoaBase`; `Atleta` estende `Pessoa` (3 níveis)
- **Polimorfismo** — `Atleta` sobrescreve `classificarIMC()` com faixas diferenciadas
- **Encapsulamento** — atributos `private` com getters/setters e validação
- **Composição** — `SistemaIMC` possui um objeto `Historico` (relação "tem-um")
- **Recursão** — `CalculadoraRecursiva.potencia()` calcula altura² sem `Math.pow()`
- **Tratamento de exceções** — `EntradaInvalidaException` com blocos try/catch
- **Gerenciamento de dependências** — Maven com JUnit Jupiter

## Autor

Rafael de Morais — Análise e Desenvolvimento de Sistemas — CEUB 2026.1