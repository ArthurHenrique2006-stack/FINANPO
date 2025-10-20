// Arthur Henrique de Melo Almeida 2706920

public class Transferencia extends Transacao implements ValidacaoFinanceira {

    private String contaOrigem;
    private String contaDestino;

    public Transferencia() {
        super();
        contaOrigem = "";
        contaDestino = "";
    }

    //Sobrescrita
    @Override
    public String validar() {
        String resultado = "\nValidando a transferência... \nValor R$" + String.format("%.2f", getValor());
        if (contaOrigem != null && !contaOrigem.isEmpty() && contaDestino != null && !contaDestino.isEmpty() && getValor() > 0) {
            resultado += "\nTransferência válida.";
        } else {
            resultado += "\nAtenção: dados da transferência inválidos (verifique contas e valor).";
        }
        return resultado;
    }
    
    //Sobrescrita
    @Override
    public String emitirComprovante() {
        return "...Comprovante da Transferência ID " + getId() + " emitido...";
    }

    public String getDetalhesEspecificos() {
        return "\n-- Transferência Bancária --" +
               "\nDe: " + contaOrigem + " | Para: " + contaDestino;
    }

    public String getDetalhesCompletos() {
        return super.getDetalhes() + this.getDetalhesEspecificos();
    }

    public String getContaOrigem() {
        return contaOrigem;
    }

    public void setContaOrigem(String contaOrigem) throws ContaInvalidaException {
        if (contaOrigem == null || contaOrigem.trim().isEmpty()) {
            throw new ContaInvalidaException();
        }
        this.contaOrigem = contaOrigem;
    }

    public String getContaDestino() {
        return contaDestino;
    }

    public void setContaDestino(String contaDestino) throws ContaInvalidaException {
        if (contaDestino == null || contaDestino.trim().isEmpty()) {
            throw new ContaInvalidaException();
        }
        this.contaDestino = contaDestino;
    }
}