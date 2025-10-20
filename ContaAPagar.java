// Arthur Henrique de Melo Almeida 2706920

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ContaAPagar extends Transacao implements ValidacaoFinanceira, Relatorio {

    private LocalDate dataVencimento;
    private String codigoDeBarras;

    public ContaAPagar() {
        super();
        dataVencimento = null;
        codigoDeBarras = "";
    }

    //Sobrescrita
    @Override
    public String validar() {
        String resultado = "\nValidando a conta... \nValor R$" + String.format("%.2f", getValor());
        if (getValor() >= ValidacaoFinanceira.LIMITE_MINIMO_VALOR) {
            resultado += "\nConta válida.";
        } else {
            resultado += "\nAtenção: valor da conta abaixo do minimo.";
        }
        return resultado;
    }

    //Sobrescrita
    @Override
    public String emitirComprovante() {
        return "...Comprovante da Conta ID " + getId() + " emitido...";
    }

    //Sobrescrita
    @Override
    public String gerarLinha() {
        return "Informacoes -> ID: " + getId() +
            " | Vencimento: " + dataVencimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) +
            " | Fornecedor: " + getFornecedor().getRazaoSocial(); //Reflexividade
    }

    public String getDetalhesEspecificos() {
        return "\n-- Conta a pagar --" +
               "\nEsta é uma conta a pagar com vencimento em: " + dataVencimento.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public String getDetalhesCompletos() {
        return super.getDetalhes() + this.getDetalhesEspecificos();
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public String getCodigoDeBarras() {
        return codigoDeBarras;
    }

    public void setCodigoDeBarras(String codigoDeBarras) {
        this.codigoDeBarras = codigoDeBarras;
    }
}