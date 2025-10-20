// Arthur Henrique de Melo Almeida 2706920

public abstract class Transacao {
    private int id;
    private String descricao;
    private double valor;
    private Fornecedor fornecedor;

    public Transacao() {
        id = 0;
        descricao = "";
        valor = 0.0;
        fornecedor = new Fornecedor();
    }

    public String getDetalhes() {
        return "\n-- Detalhes da Transacao --" +
               "\nID: " + id +
               "\nDescrição: " + descricao +
               "\nValor: R$" + String.format("%.2f", valor);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) throws DescricaoEmBrancoException {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new DescricaoEmBrancoException();
        }
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) throws ValorInvalidoException {
        if (valor <= 0) {
            throw new ValorInvalidoException();
        }
        this.valor = valor;
    }

    //Sobrecarga
    public void setValor(String valor) throws ValorInvalidoException, NumberFormatException {
        try {
            double valorDouble = Double.parseDouble(valor);
            if (valorDouble <= 0) {
                throw new ValorInvalidoException();
            }
            this.valor = valorDouble;
        } catch (NumberFormatException nfe) {
            throw new NumberFormatException("ERRO: O valor digitado não é um número válido.");
        }
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }
}