package model;

import exceptions.OperacaoInvalidaException;
import exceptions.SaldoInsuficienteException;
import interfaces.Bloqueavel;

import java.time.YearMonth;

/**
 * Conta salário sem rendimento, sem imposto e com limite de um saque por mês.
 */
public class ContaSalario extends ContaBancaria implements Bloqueavel {

    private YearMonth mesUltimoSaque;

    public ContaSalario(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public double calcularRendimento() {
        return 0.0;
    }

    @Override
    public void sacar(double valor) throws OperacaoInvalidaException, SaldoInsuficienteException {
        YearMonth mesAtual = YearMonth.now();

        if (mesUltimoSaque != null && mesUltimoSaque.equals(mesAtual)) {
            throw new OperacaoInvalidaException(
                    "Conta Salário permite apenas um saque por mês."
            );
        }

        super.sacar(valor);
        mesUltimoSaque = mesAtual;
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
