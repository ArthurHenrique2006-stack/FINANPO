// Arthur Henrique de Melo Almeida 2706920

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class TstSis {

    private static Leitura leitor = Leitura.geraLeitura();
    private static List<ContaAPagar> contasPagar = new ArrayList<>();
    private static List<ContaAReceber> contasReceber = new ArrayList<>();
    private static List<Transferencia> transferencias = new ArrayList<>();

    public static void main(String[] args) {
        int opcao = -1;

        do {
            exibirMenu();
            String entrada = leitor.entDados("\nEscolha uma opcao: ");

            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("\nERRO: Por favor, digite um número válido.");
                opcao = -1;
                continue;
            }

            switch (opcao) {
                case 1:
                    lancarContaAPagar();
                    break;
                case 2:
                    lancarContaAReceber();
                    break;
                case 3:
                    lancarTransferencia();
                    break;
                case 4:
                    listarContasAPagar();
                    break;
                case 5:
                    listarContasAReceber();
                    break;
                case 6:
                    listarTransferencias();
                    break;
                case 0:
                    System.out.println("\nSaindo do sistema...");
                    break;
                default:
                    System.out.println("\nOpcao inválida! Tente novamente.");
                    break;
            }

            if (opcao != 0) {
                leitor.entDados("\nPressione ENTER para continuar...");
            }

        } while (opcao != 0);

        System.out.println("Programa encerrado.");
    }

    public static void exibirMenu() {
        System.out.println("\n\n--- SISTEMA FINANCEIRO ---");
        System.out.println("1) Lançar Conta a Pagar");
        System.out.println("2) Lançar Conta a Receber");
        System.out.println("3) Lançar Transferência");
        System.out.println("--- RELATÓRIOS ---");
        System.out.println("4) Listar Contas a Pagar");
        System.out.println("5) Listar Contas a Receber");
        System.out.println("6) Listar Transferências");
        System.out.println("0) Sair");
    }

    public static void lancarContaAPagar() {
        System.out.println("\n============ NOVA CONTA A PAGAR ============");
        ContaAPagar conta = new ContaAPagar();
        conta.setId(contasPagar.size() + 1);

        boolean dadosValidos = false;
        while (!dadosValidos) {
            try {
                String razaoSocial = leitor.entDados("Digite a Razão Social do Fornecedor: ");
                conta.getFornecedor().setRazaoSocial(razaoSocial); //Reflexividade
                String cnpj = leitor.entDados("Digite o CNPJ do Fornecedor(ex 12.345.678/0001-09): ");
                conta.getFornecedor().setCnpj(cnpj); //Reflexividade
                String desc = leitor.entDados("Digite a descrição da conta (texto): ");
                conta.setDescricao(desc);
                String valorDigitado = leitor.entDados("Digite o valor da conta a pagar (ex: 150.75): ");
                conta.setValor(valorDigitado);
                String dataVencimentoStr = leitor.entDados("Digite a data de vencimento (formato dd/mm/aaaa): ");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate dataVencimento = LocalDate.parse(dataVencimentoStr, formatter);
                conta.setDataVencimento(dataVencimento);
                dadosValidos = true;
            } catch (DescricaoEmBrancoException | ValorInvalidoException | FornecedorInvalidoException e) {
                System.out.println("\n" + e.getMessage());
                System.out.println("Por favor, tente novamente.\n");
            } catch (NumberFormatException e) {
                System.out.println("\nERRO: O valor digitado não é um número válido.");
                System.out.println("Por favor, tente novamente.\n");
            } catch (DateTimeParseException e) {
                System.out.println("\nERRO: Formato de data inválido. Use dd/mm/aaaa.");
                System.out.println("Por favor, tente novamente.\n");
            }
        }
        System.out.println(conta.validar());
        System.out.println(conta.gerarLinha());
        System.out.println(conta.emitirComprovante());
        System.out.println(conta.getDetalhesCompletos());
        contasPagar.add(conta);
        System.out.println("\nConta a pagar cadastrada com sucesso!");
    }

    public static void lancarContaAReceber() {
        System.out.println("\n\n============ NOVA CONTA A RECEBER ============");
        ContaAReceber conta = new ContaAReceber();
        conta.setId(contasReceber.size() + 1);

        boolean dadosValidos = false;
        while(!dadosValidos) {
            try {
                String cliente = leitor.entDados("Digite o nome do Cliente: ");
                conta.setCliente(cliente);
                String desc = leitor.entDados("Digite a descrição da conta (texto): ");
                conta.setDescricao(desc);
                String valorDigitado = leitor.entDados("Digite o valor da conta a receber (ex: 1250.00): ");
                conta.setValor(valorDigitado);
                String dataRecebimentoStr = leitor.entDados("Digite a data de recebimento (formato dd/mm/aaaa): ");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate dataRecebimento = LocalDate.parse(dataRecebimentoStr, formatter);
                conta.setDataRecebimento(dataRecebimento);
                dadosValidos = true;
            } catch (DescricaoEmBrancoException | ValorInvalidoException | ClienteInvalidoException e) {
                System.out.println("\n" + e.getMessage());
                System.out.println("Por favor, tente novamente.\n");
            } catch (NumberFormatException e) {
                System.out.println("\nERRO: O valor digitado não é um número válido.");
                System.out.println("Por favor, tente novamente.\n");
            } catch (DateTimeParseException e) {
                System.out.println("\nERRO: Formato de data inválido. Use dd/mm/aaaa.");
                System.out.println("Por favor, tente novamente.\n");
            }
        }
        System.out.println(conta.validar());
        System.out.println(conta.gerarLinha());
        System.out.println(conta.emitirComprovante());
        System.out.println(conta.getDetalhesCompletos());
        contasReceber.add(conta);
        System.out.println("\nConta a receber cadastrada com sucesso!");
    }

    public static void lancarTransferencia() {
        System.out.println("\n\n============ NOVA TRANSFERÊNCIA ============");
        Transferencia transf = new Transferencia();
        transf.setId(transferencias.size() + 1);

        boolean dadosValidos = false;
        while(!dadosValidos) {
            try {
                String contaOrigem = leitor.entDados("Digite a Conta de Origem (ex: 1234-5 / CC 67890-1): ");
                transf.setContaOrigem(contaOrigem);
                String contaDestino = leitor.entDados("Digite a Conta de Destino (ex: 5678-9 / CC 12345-6): ");
                transf.setContaDestino(contaDestino);
                String desc = leitor.entDados("Digite a descrição da transferência (texto): ");
                transf.setDescricao(desc);
                String valorDigitado = leitor.entDados("Digite o valor da transferência (ex: 300.00): ");
                transf.setValor(valorDigitado);
                dadosValidos = true;
            } catch (DescricaoEmBrancoException | ValorInvalidoException | ContaInvalidaException e) {
                System.out.println("\n" + e.getMessage());
                System.out.println("Por favor, tente novamente.\n");
            } catch (NumberFormatException e) {
                System.out.println("\nERRO: O valor digitado não é um número válido.");
                System.out.println("Por favor, tente novamente.\n");
            }
        }
        System.out.println(transf.validar());
        System.out.println(transf.emitirComprovante());
        System.out.println(transf.getDetalhesCompletos());
        transferencias.add(transf);
        System.out.println("\nTransferência cadastrada com sucesso!");
    }

    public static void listarContasAPagar() {
        System.out.println("\n\n============ RELATÓRIO: CONTAS A PAGAR ============");
        if(contasPagar.isEmpty()) {
            System.out.println("Nenhuma conta a pagar cadastrada.");
            return;
        }
        for(ContaAPagar conta : contasPagar) {
            System.out.println("-------------------------------------");
            System.out.println(conta.gerarLinha() + " | CNPJ: " + conta.getFornecedor().getCnpj()); //Reflexividade
        }
        System.out.println("-------------------------------------");
    }

    public static void listarContasAReceber() {
        System.out.println("\n\n============ RELATÓRIO: CONTAS A RECEBER ============");
        if(contasReceber.isEmpty()) {
            System.out.println("Nenhuma conta a receber cadastrada.");
            return;
        }
        for(ContaAReceber conta : contasReceber) {
            System.out.println("-------------------------------------");
            System.out.println(conta.gerarLinha());
        }
        System.out.println("-------------------------------------");
    }

    public static void listarTransferencias() {
        System.out.println("\n\n============ RELATÓRIO: TRANSFERÊNCIAS ============");
        if(transferencias.isEmpty()) {
            System.out.println("Nenhuma transferência cadastrada.");
            return;
        }
        for(Transferencia transf : transferencias) {
            System.out.println("-------------------------------------");
            System.out.println(transf.getDetalhesCompletos());
        }
        System.out.println("-------------------------------------");
    }
}