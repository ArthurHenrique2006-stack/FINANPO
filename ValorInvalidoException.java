// Arthur Henrique de Melo Almeida 2706920

public class ValorInvalidoException extends Exception {

    public ValorInvalidoException() {
        super("ERRO: O valor informado é inválido (deve ser maior que zero).");
    }

    public ValorInvalidoException(String message) {
        super(message);
    }
}