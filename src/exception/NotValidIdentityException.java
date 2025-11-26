package exception;

public class NotValidIdentityException extends RuntimeException {
    public NotValidIdentityException(String mensagem) {
        super(mensagem);
    }
}