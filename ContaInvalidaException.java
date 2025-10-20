// Arthur Henrique de Melo Almeida

public class ContaInvalidaException extends Exception {

    public ContaInvalidaException() {
        super("ERRO: A conta de origem e a de destino não podem estar em branco.");
    }

    public ContaInvalidaException(String message) {
        super(message);
    }
}