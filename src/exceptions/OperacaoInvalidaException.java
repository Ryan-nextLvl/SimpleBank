package exceptions;

/**
 * Exceção lançada quando uma operação bancária não pode ser realizada.
 */
public class OperacaoInvalidaException extends Exception {

    public OperacaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}
