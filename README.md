# 🏦 Sistema de Conta Bancária Digital

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![POO](https://img.shields.io/badge/Paradigma-POO-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Concluído-success?style=for-the-badge)
![Licença](https://img.shields.io/badge/Licença-Acadêmica-lightgrey?style=for-the-badge)

> Projeto acadêmico desenvolvido para a disciplina de **Programação Orientada a Objetos**, simulando um sistema bancário digital com múltiplos tipos de conta, regras de negócio distintas e tratamento robusto de exceções.

---

## 📋 Descrição do Projeto

O **Sistema de Conta Bancária Digital** é uma aplicação console desenvolvida em Java que modela operações bancárias fundamentais — depósito, saque, rendimento e tributação — por meio de uma arquitetura orientada a objetos.

O sistema suporta três tipos de conta (`ContaCorrente`, `ContaPoupanca` e `ContaSalario`), cada uma com comportamentos específicos herdados de uma classe abstrata comum (`ContaBancaria`). A solução demonstra na prática os pilares da POO, incluindo polimorfismo, interfaces, encapsulamento e exceções customizadas.

---

## 🎯 Objetivos Acadêmicos

Este trabalho foi elaborado com os seguintes objetivos de aprendizagem:

| # | Objetivo |
|---|----------|
| 1 | Modelar um domínio real (sistema bancário) utilizando **classes, herança e abstração** |
| 2 | Aplicar **polimorfismo** para tratar diferentes tipos de conta de forma uniforme |
| 3 | Definir **contratos de comportamento** por meio de interfaces (`Tributavel`, `Bloqueavel`) |
| 4 | Implementar **encapsulamento** com atributos privados e acesso controlado |
| 5 | Criar e tratar **exceções customizadas** para regras de negócio específicas |
| 6 | Demonstrar **boas práticas** de organização de pacotes e convenções Java |
| 7 | Validar o sistema por meio de uma classe `Main` com cenários de teste |

---

## 🧠 Conceitos de POO Utilizados

```
┌─────────────────────────────────────────────────────────────┐
│                    ContaBancaria (abstrata)                  │
│         depositar() · sacar() · calcularRendimento()*        │
└──────────────┬──────────────────┬───────────────────────────┘
               │                  │                  │
        ContaCorrente       ContaPoupanca       ContaSalario
     Tributavel + Bloqueavel  Tributavel + Bloqueavel  Bloqueavel
```

| Conceito | Onde é aplicado |
|----------|-----------------|
| **Abstração** | Classe abstrata `ContaBancaria` com método `calcularRendimento()` abstrato |
| **Herança** | `ContaCorrente`, `ContaPoupanca` e `ContaSalario` estendem `ContaBancaria` |
| **Polimorfismo** | `List<ContaBancaria>` invocando `calcularRendimento()` em tempo de execução |
| **Encapsulamento** | Atributos `private` com getters e métodos `protected` na classe base |
| **Interfaces** | `Tributavel` e `Bloqueavel` definem contratos implementados pelas subclasses |
| **Exceções** | `SaldoInsuficienteException` e `OperacaoInvalidaException` para fluxos de erro |

---

## � Diagrama UML

![Diagrama UML](docs/Diagrama%20SImpleBank.png)

---

## �📁 Estrutura de Diretórios

```
SimpleBank/
│
├── README.md
│
└── src/
    ├── exceptions/
    │   ├── SaldoInsuficienteException.java
    │   └── OperacaoInvalidaException.java
    │
    ├── interfaces/
    │   ├── Tributavel.java
    │   └── Bloqueavel.java
    │
    └── model/
        ├── ContaBancaria.java      ← Classe abstrata
        ├── ContaCorrente.java
        ├── ContaPoupanca.java
        ├── ContaSalario.java
        └── Main.java               ← Classe de demonstração
```

---

## 🏗️ Principais Classes

### `ContaBancaria` *(abstrata)*

Classe base que centraliza os atributos e operações comuns a todas as contas.

| Atributo | Tipo | Descrição |
|----------|------|-----------|
| `numero` | `int` | Número gerado automaticamente |
| `titular` | `String` | Nome do titular da conta |
| `saldo` | `double` | Saldo atual |
| `ativa` | `boolean` | Indica se a conta está ativa ou bloqueada |

**Métodos principais:** `depositar()`, `sacar()`, `calcularRendimento()` *(abstrato)*

**Validações:**
- Titular não pode ser nulo ou vazio → `IllegalArgumentException`
- Valor de depósito/saque deve ser maior que zero → `OperacaoInvalidaException`
- Conta bloqueada não permite operações → `OperacaoInvalidaException`
- Saldo insuficiente → `SaldoInsuficienteException`

---

### `ContaCorrente`

| Característica | Valor / Comportamento |
|----------------|----------------------|
| Cheque especial | R$ 1.000,00 |
| Rendimento | 0% |
| Imposto | 0,38% por saque |
| Interfaces | `Tributavel`, `Bloqueavel` |

O saque pode utilizar o limite de cheque especial quando o saldo é insuficiente.

---

### `ContaPoupanca`

| Característica | Valor / Comportamento |
|----------------|----------------------|
| Rendimento | 0,5% do saldo |
| Imposto | 22,5% sobre o rendimento |
| Interfaces | `Tributavel`, `Bloqueavel` |

---

### `ContaSalario`

| Característica | Valor / Comportamento |
|----------------|----------------------|
| Rendimento | Não possui |
| Imposto | Não possui |
| Limite de saque | Máximo de **1 saque por mês** |
| Interfaces | `Bloqueavel` |

---

### `Main`

Classe de entrada do programa. Responsável por:

- Instanciar as três tipos de conta
- Demonstrar **polimorfismo** com `List<ContaBancaria>`
- Exibir rendimentos e impostos
- Capturar e exibir `SaldoInsuficienteException` e `OperacaoInvalidaException`

---

## 🔌 Interfaces

### `Tributavel`

```java
public interface Tributavel {
    double calcularImposto();
}
```

Define o contrato para contas sujeitas a tributação. Implementada por `ContaCorrente` e `ContaPoupanca`.

---

### `Bloqueavel`

```java
public interface Bloqueavel {
    void bloquear();
    void desbloquear();
    boolean isAtiva();
}
```

Define o contrato para contas que podem ser bloqueadas e desbloqueadas. Implementada por todas as subclasses.

---

## ⚠️ Exceções Customizadas

| Exceção | Herança | Tipo | Quando é lançada |
|---------|---------|------|------------------|
| `SaldoInsuficienteException` | `RuntimeException` | **Unchecked** | Saldo (e cheque especial, se houver) insuficiente para o saque |
| `OperacaoInvalidaException` | `Exception` | **Checked** | Conta bloqueada, valor inválido ou violação de regra de negócio |

**Exemplo de tratamento na `Main`:**

```java
try {
    contaPoupanca.sacar(5000.0);
} catch (OperacaoInvalidaException e) {
    System.out.println("Operação inválida: " + e.getMessage());
} catch (SaldoInsuficienteException e) {
    System.out.println("Saldo insuficiente: " + e.getMessage());
}
```

---

## ✅ Funcionalidades Implementadas

- [x] Criação de contas com titular e saldo inicial
- [x] Depósito com validação de valor positivo
- [x] Saque com validação de saldo e regras específicas por tipo
- [x] Cheque especial na `ContaCorrente` (limite de R$ 1.000,00)
- [x] Cálculo de rendimento polimórfico
- [x] Cálculo de imposto via interface `Tributavel`
- [x] Bloqueio e desbloqueio de contas via interface `Bloqueavel`
- [x] Limite de um saque por mês na `ContaSalario`
- [x] Geração automática de número de conta
- [x] Tratamento de exceções customizadas na classe `Main`
- [x] Validação de titular no construtor

---

## 💻 Exemplo de Execução

Ao executar a classe `Main`, o sistema exibe no console os cenários de teste:

```
=== Sistema de Conta Bancária Digital ===

--- Contas criadas ---
ContaCorrente [nº 1001, titular=Ana Silva, saldo=R$ 500,00, ativa=true]
ContaPoupanca [nº 1002, titular=Bruno Costa, saldo=R$ 2000,00, ativa=true]
ContaSalario [nº 1003, titular=Carla Mendes, saldo=R$ 3500,00, ativa=true]

--- Polimorfismo: calcularRendimento() ---
ContaCorrente -> Rendimento: R$ 0,00
ContaPoupanca -> Rendimento: R$ 10,00
ContaSalario -> Rendimento: R$ 0,00

--- Tributação (interface Tributavel) ---
ContaCorrente -> Imposto: R$ 0,00
ContaPoupanca -> Imposto: R$ 2,25
ContaSalario -> Sem tributação

--- Operações de saque ---
Saque de R$ 800,00 na Conta Corrente (com cheque especial). Saldo: R$ -300,00
Imposto acumulado por saques: R$ 3,04

--- Tratamento: SaldoInsuficienteException ---
Exceção capturada -> Saldo insuficiente. Saldo atual: R$ 2000,00

--- Tratamento: OperacaoInvalidaException (conta bloqueada) ---
Conta Salário bloqueada.
Exceção capturada -> Conta bloqueada. Operação não permitida.

--- Tratamento: OperacaoInvalidaException (limite mensal) ---
Primeiro saque do mês realizado. Saldo: R$ 3000,00
Exceção capturada -> Conta Salário permite apenas um saque por mês.

=== Fim dos testes ===
```

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Finalidade |
|------------|------------|
| **Java (JDK 17+)** | Linguagem principal do projeto |
| **Programação Orientada a Objetos** | Paradigma de desenvolvimento |
| **Collections Framework** | `ArrayList` e `List<ContaBancaria>` para polimorfismo |
| **java.time.YearMonth** | Controle de limite mensal de saques na `ContaSalario` |

---

## 🚀 Como Executar Localmente

### Pré-requisitos

- [JDK 17 ou superior](https://www.oracle.com/java/technologies/downloads/) instalado
- Terminal (PowerShell, CMD, Git Bash ou terminal Linux/macOS)

### Verificar instalação do Java

```bash
java -version
javac -version
```

### Compilar o projeto

Navegue até a pasta `src` e compile todos os arquivos:

```bash
cd src
javac exceptions/*.java interfaces/*.java model/*.java
```

### Executar o sistema

```bash
java model.Main
```

### Execução em uma única linha (Windows PowerShell)

```powershell
cd src; javac exceptions/*.java interfaces/*.java model/*.java; java model.Main
```

---

## 👨‍💻 Autor

**Ryan Antunes**

| | |
|---|---|
| 🎓 **Curso** | Engenharia de Software |
| 📚 **Disciplina** | Programação Orientada a Objetos |
| 💻 **Linguagem** | Java |

---

## 📜 Licença Acadêmica

Este projeto foi desenvolvido exclusivamente para fins **educacionais e acadêmicos**, como parte da avaliação da disciplina de Programação Orientada a Objetos do curso de Engenharia de Software.

O código pode ser consultado, estudado e utilizado como referência para aprendizado. A reprodução integral ou apresentação como trabalho próprio em outros contextos acadêmicos deve respeitar as normas de integridade e citação da instituição de ensino.

---

<div align="center">

**Desenvolvido com dedicação para a disciplina de Programação Orientada a Objetos**

🏦 *SimpleBank — Sistema de Conta Bancária Digital*

</div>
