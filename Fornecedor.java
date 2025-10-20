// Arthur Henrique de Melo Almeida 2706920

public class Fornecedor {
    private String razaoSocial;
    private String cnpj;

    public Fornecedor() {
        razaoSocial = "";
        cnpj = "";
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) throws FornecedorInvalidoException {
        if (razaoSocial == null || razaoSocial.trim().isEmpty()) {
            throw new FornecedorInvalidoException();
        }
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) throws FornecedorInvalidoException {
        if (cnpj == null || cnpj.trim().isEmpty()) {
            throw new FornecedorInvalidoException();
        }
        this.cnpj = cnpj;
    }
}