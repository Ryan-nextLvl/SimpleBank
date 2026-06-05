package interfaces;

/**
 * Interface para contas que podem ser bloqueadas e desbloqueadas.
 */
public interface Bloqueavel {

    void bloquear();

    void desbloquear();

    boolean isAtiva();
}
