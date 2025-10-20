// Arthur Henrique de Melo Almeida 2706920

public interface ValidacaoFinanceira {
    double LIMITE_MINIMO_VALOR = 1.0;

    String validar();
    String emitirComprovante();
}