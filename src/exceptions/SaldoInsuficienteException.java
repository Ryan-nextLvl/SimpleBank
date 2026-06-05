package exceptions;

/**
 * Exceção lançada quando não há saldo suficiente para realizar um saque.
 */
public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
