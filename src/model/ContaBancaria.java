package model;

import exceptions.OperacaoInvalidaException;
import exceptions.SaldoInsuficienteException;

/**
 * Classe abstrata que representa uma conta bancária genérica.
 */
public abstract class ContaBancaria {

    private static int proximoNumero = 1001;

    private final int numero;
    private final String titular;
    private double saldo;
    private boolean ativa;

    public ContaBancaria(String titular, double saldoInicial) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("O titular não pode ser nulo ou vazio.");
        }

        this.numero = proximoNumero++;
        this.titular = titular.trim();
        this.saldo = saldoInicial;
        this.ativa = true;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    protected boolean isContaAtiva() {
        return ativa;
    }

    protected void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public void depositar(double valor) throws OperacaoInvalidaException {
        validarContaAtiva();
        validarValorPositivo(valor, "depósito");

        saldo += valor;
    }

    public void sacar(double valor) throws OperacaoInvalidaException, SaldoInsuficienteException {
        validarContaAtiva();
        validarValorPositivo(valor, "saque");
        validarSaldoSuficiente(valor);

        saldo -= valor;
    }

    protected void validarContaAtiva() throws OperacaoInvalidaException {
        if (!ativa) {
            throw new OperacaoInvalidaException("Conta bloqueada. Operação não permitida.");
        }
    }

    protected void validarValorPositivo(double valor, String operacao) throws OperacaoInvalidaException {
        if (valor <= 0) {
            throw new OperacaoInvalidaException(
                    "O valor do " + operacao + " deve ser maior que zero."
            );
        }
    }

    protected void validarSaldoSuficiente(double valor) throws SaldoInsuficienteException {
        if (saldo < valor) {
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente. Saldo atual: R$ " + String.format("%.2f", saldo)
            );
        }
    }

    public abstract double calcularRendimento();

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + " [nº " + numero
                + ", titular=" + titular
                + ", saldo=R$ " + String.format("%.2f", saldo)
                + ", ativa=" + ativa + "]";
    }
}
