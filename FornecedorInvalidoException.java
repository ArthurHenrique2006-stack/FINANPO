// Arthur Henrique de Melo Almeida 2706920

public class FornecedorInvalidoException extends Exception {

    public FornecedorInvalidoException() {
        super("ERRO: A Razão Social e o CNPJ do fornecedor não podem estar em branco.");
    }

    public FornecedorInvalidoException(String message) {
        super(message);
    }
}