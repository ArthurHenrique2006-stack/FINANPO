// Arthur Henrique de Melo Almeida 2706920

public class DescricaoEmBrancoException extends Exception {

    public DescricaoEmBrancoException() {
        super("ERRO: A descrição não pode estar em branco.");
    }

    public DescricaoEmBrancoException(String message) {
        super(message);
    }
}