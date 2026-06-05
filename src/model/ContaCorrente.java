package model;

import exceptions.OperacaoInvalidaException;
import exceptions.SaldoInsuficienteException;
import interfaces.Bloqueavel;
import interfaces.Tributavel;

/**
 * Conta corrente com cheque especial e tributação por saque.
 */
public class ContaCorrente extends ContaBancaria implements Tributavel, Bloqueavel {

    private static final double LIMITE_CHEQUE_ESPECIAL = 1000.0;
    private static final double ALIQUOTA_IMPOSTO_SAQUE = 0.0038;

    private double totalImpostoSaques;

    public ContaCorrente(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public double calcularRendimento() {
        return 0.0;
    }

    @Override
    public double calcularImposto() {
        return totalImpostoSaques;
    }

    @Override
    public void sacar(double valor) throws OperacaoInvalidaException, SaldoInsuficienteException {
        validarContaAtiva();
        validarValorPositivo(valor, "saque");

        double saldoDisponivel = getSaldo() + LIMITE_CHEQUE_ESPECIAL;
        if (valor > saldoDisponivel) {
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente mesmo com cheque especial. Disponível: R$ "
                            + String.format("%.2f", saldoDisponivel)
            );
        }

        setSaldo(getSaldo() - valor);
        totalImpostoSaques += valor * ALIQUOTA_IMPOSTO_SAQUE;
    }

    @Override
    public void bloquear() {
        setAtiva(false);
    }

    @Override
    public void desbloquear() {
        setAtiva(true);
    }

    @Override
    public boolean isAtiva() {
        return isContaAtiva();
    }

    public double getLimiteChequeEspecial() {
        return LIMITE_CHEQUE_ESPECIAL;
    }
}
