// Arthur Henrique de Melo Almeida 2706920

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ContaAReceber extends Transacao implements ValidacaoFinanceira, Relatorio {

    private LocalDate dataRecebimento;
    private String cliente;

    public ContaAReceber() {
        super();
        dataRecebimento = null;
        cliente = "";
    }

    //Sobrescrita
    @Override
    public String validar() {
        String resultado = "\nValidando a conta a receber... \nValor R$" + String.format("%.2f", getValor());
        if (getValor() > 0) {
            resultado += "\nConta a receber válida.";
        } else {
            resultado += "\nAtenção: valor da conta a receber deve ser positivo.";
        }
        return resultado;
    }
    
    //Sobrescrita
    @Override
    public String emitirComprovante() {
        return "...Comprovante da Conta a Receber ID " + getId() + " emitido...";
    }

    //Sobrescrita
    @Override
    public String gerarLinha() {
        return "Informacoes -> ID: " + getId() +
            " | Data de Recebimento: " + dataRecebimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
            " | Cliente: " + cliente;
    }

    public String getDetalhesEspecificos() {
        return "\n-- Conta a Receber --" +
               "\nEsta é uma conta a receber com data para: " + dataRecebimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public String getDetalhesCompletos() {
        return super.getDetalhes() + this.getDetalhesEspecificos();
    }

    public LocalDate getDataRecebimento() {
        return dataRecebimento;
    }

    public void setDataRecebimento(LocalDate dataRecebimento) {
        this.dataRecebimento = dataRecebimento;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) throws ClienteInvalidoException {
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new ClienteInvalidoException();
        }
        this.cliente = cliente;
    }
}