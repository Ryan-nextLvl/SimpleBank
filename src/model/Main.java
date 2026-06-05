package model;

import exceptions.OperacaoInvalidaException;
import exceptions.SaldoInsuficienteException;
import interfaces.Tributavel;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe principal para demonstrar o sistema bancário e os conceitos de POO.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Sistema de Conta Bancária Digital ===\n");

        List<ContaBancaria> contas = new ArrayList<>();

        ContaCorrente contaCorrente = new ContaCorrente("Ana Silva", 500.0);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Bruno Costa", 2000.0);
        ContaSalario contaSalario = new ContaSalario("Carla Mendes", 3500.0);

        contas.add(contaCorrente);
        contas.add(contaPoupanca);
        contas.add(contaSalario);

        System.out.println("--- Contas criadas ---");
        for (ContaBancaria conta : contas) {
            System.out.println(conta);
        }

        System.out.println("\n--- Polimorfismo: calcularRendimento() ---");
        for (ContaBancaria conta : contas) {
            double rendimento = conta.calcularRendimento();
            System.out.printf(
                    "%s -> Rendimento: R$ %.2f%n",
                    conta.getClass().getSimpleName(),
                    rendimento
            );
        }

        System.out.println("\n--- Tributação (interface Tributavel) ---");
        for (ContaBancaria conta : contas) {
            if (conta instanceof Tributavel tributavel) {
                System.out.printf(
                        "%s -> Imposto: R$ %.2f%n",
                        conta.getClass().getSimpleName(),
                        tributavel.calcularImposto()
                );
            } else {
                System.out.printf(
                        "%s -> Sem tributação%n",
                        conta.getClass().getSimpleName()
                );
            }
        }

        System.out.println("\n--- Operações de saque ---");
        try {
            contaCorrente.sacar(800.0);
            System.out.printf(
                    "Saque de R$ 800,00 na Conta Corrente (com cheque especial). Saldo: R$ %.2f%n",
                    contaCorrente.getSaldo()
            );
            System.out.printf(
                    "Imposto acumulado por saques: R$ %.2f%n",
                    contaCorrente.calcularImposto()
            );
        } catch (OperacaoInvalidaException e) {
            System.out.println("Operação inválida: " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Saldo insuficiente: " + e.getMessage());
        }

        System.out.println("\n--- Tratamento: SaldoInsuficienteException ---");
        try {
            contaPoupanca.sacar(5000.0);
        } catch (OperacaoInvalidaException e) {
            System.out.println("Operação inválida: " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Exceção capturada -> " + e.getMessage());
        }

        System.out.println("\n--- Tratamento: OperacaoInvalidaException (conta bloqueada) ---");
        contaSalario.bloquear();
        System.out.println("Conta Salário bloqueada.");

        try {
            contaSalario.depositar(100.0);
        } catch (OperacaoInvalidaException e) {
            System.out.println("Exceção capturada -> " + e.getMessage());
        }

        contaSalario.desbloquear();
        System.out.println("Conta Salário desbloqueada.");

        System.out.println("\n--- Tratamento: OperacaoInvalidaException (limite mensal) ---");
        try {
            contaSalario.sacar(500.0);
            System.out.printf(
                    "Primeiro saque do mês realizado. Saldo: R$ %.2f%n",
                    contaSalario.getSaldo()
            );

            contaSalario.sacar(100.0);
        } catch (OperacaoInvalidaException e) {
            System.out.println("Exceção capturada -> " + e.getMessage());
        } catch (SaldoInsuficienteException e) {
            System.out.println("Saldo insuficiente: " + e.getMessage());
        }

        System.out.println("\n--- Validação de titular inválido ---");
        try {
            new ContaCorrente("", 100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Exceção capturada -> " + e.getMessage());
        }

        System.out.println("\n=== Fim dos testes ===");
    }
}
