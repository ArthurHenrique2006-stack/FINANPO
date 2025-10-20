// Arthur Henrique de Melo Almeida 2706920

public class ClienteInvalidoException extends Exception {

    public ClienteInvalidoException() {
        super("ERRO: O nome do cliente não pode estar em branco.");
    }

    public ClienteInvalidoException(String message) {
        super(message);
    }
}