package model;

import interfaces.Bloqueavel;
import interfaces.Tributavel;

/**
 * Conta poupança com rendimento mensal e tributação sobre o rendimento.
 */
public class ContaPoupanca extends ContaBancaria implements Tributavel, Bloqueavel {

    private static final double TAXA_RENDIMENTO = 0.005;
    private static final double ALIQUOTA_IMPOSTO = 0.225;

    public ContaPoupanca(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public double calcularRendimento() {
        return getSaldo() * TAXA_RENDIMENTO;
    }

    @Override
    public double calcularImposto() {
        return calcularRendimento() * ALIQUOTA_IMPOSTO;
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
}
