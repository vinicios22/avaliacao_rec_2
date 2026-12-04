import java.util.Scanner;

public class ControleFinanceiro {
    public static void main(String[] args) {
        // Garante acentuação correta no console e inicializa a leitura de dados
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        Scanner scanner = new Scanner(System.in);

        // Variáveis de controle financeiro
        double saldo = 0;
        double totalReceitas = 0;
        double totalDespesas = 0;
        String historicoDespesas = "";

 // Variáveis da meta financeira
        String nomeMeta = "Nenhuma meta cadastrada";
        double objetivoMeta = 0;
        double guardadoMeta = 0;

        int opcao = 0;

        // Mantém o menu ativo até o usuário escolher sair (opção 6)
        while (opcao != 6) {
            // Limpa o terminal antes de exibir o menu novamente
            System.out.print("\033[H\033[2J");
            System.out.flush();

            System.out.println("=== GESTÃO FINANCEIRA PESSOAL ===");
            System.out.println("1 - Registrar Entrada (Salário/Receita)");
            System.out.println("2 - Lançar Pagamento de Despesa");
            System.out.println("3 - Definir Objetivo Financeiro");
            System.out.println("4 - Reservar Dinheiro para o Objetivo");
            System.out.println("5 - Consultar Extrato e Resumo");
            System.out.println("6 - Encerrar Programa");
            System.out.print("Selecione a opção desejada: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consome a quebra de linha pendente no buffer

switch (opcao) {
                case 1:
                    // Registra uma nova entrada de dinheiro no saldo
                    System.out.print("Informe o valor recebido: R$ ");
                    double valorReceita = scanner.nextDouble();
                    scanner.nextLine(); // Consome a quebra de linha pendente

                    if (valorReceita <= 0) {
                        System.out.println("Atenção: O valor informado precisa ser superior a zero.");
                    } else {
                        saldo += valorReceita;
                        totalReceitas += valorReceita;
                        System.out.println("Entrada registrada no seu saldo!");
                    }
case 2:
                    // Registra uma saída e adiciona o item ao histórico de despesas
                    System.out.print("Descrição da despesa: ");
                    String nomeDespesa = scanner.nextLine();
                    System.out.print("Valor a pagar: R$ ");
                    double valorDespesa = scanner.nextDouble();
                    scanner.nextLine(); // Consome a quebra de linha pendente

                    if (valorDespesa <= 0) {
                        System.out.println("Atenção: O valor da despesa deve ser maior que zero.");
                    } else if (valorDespesa > saldo) {
                        System.out.println("Atenção: Você não possui saldo suficiente para essa conta.");
                    } else {
                        saldo -= valorDespesa;
                        totalDespesas += valorDespesa;
                        historicoDespesas = historicoDespesas + " - " + nomeDespesa + ": R$ " + valorDespesa + "\n";
                        System.out.println("Pagamento realizado com sucesso!");
                    }
                    break;

                case 3:
                    // Define o nome e o valor alvo da meta financeira
                    System.out.print("Qual é o nome do seu objetivo? ");
                    nomeMeta = scanner.nextLine();
                    System.out.print("Quanto você precisa juntar? R$ ");
                    double valorMeta = scanner.nextDouble();
                    scanner.nextLine(); // Consome a quebra de linha pendente

                    if (valorMeta <= 0) {
                        System.out.println("Atenção: O valor da meta deve ser positivo.");
                    } else {
                        objetivoMeta = valorMeta;
                        System.out.println("Objetivo financeiro definido!");
                    }
                    break;

 case 4:
                    // Transfere parte do saldo disponível para a reserva da meta
                    if (objetivoMeta <= 0) {
                        System.out.println("Atenção: Crie um objetivo na opção 3 antes de guardar dinheiro.");
                    } else {
                        System.out.print("Quanto deseja transferir para a meta? R$ ");
                        double valorGuardar = scanner.nextDouble();
                        scanner.nextLine(); // Consome a quebra de linha pendente

                        if (valorGuardar <= 0) {
                            System.out.println("Atenção: Digite um valor maior que zero.");
                        } else if (valorGuardar > saldo) {
                            System.out.println("Atenção: Saldo disponível insuficiente para essa reserva.");
                        } else {
                            saldo -= valorGuardar;
                            guardadoMeta += valorGuardar;
                            System.out.println("Dinheiro reservado com sucesso!");
                            if (guardadoMeta >= objetivoMeta) {
                                System.out.println("Excelente! Você alcançou 100% do seu objetivo!");
                            }
                        }
                    }
                    break;

                case 5:
                    // Segue direto para o bloco do caso 6 para exibir o resumo financeiro
                case 6:
                    // Calcula quanto ainda falta para atingir o objetivo
                    double restante = objetivoMeta - guardadoMeta;
                    if (restante < 0) {
                        restante = 0;
                    }

                    // Calcula o percentual concluído da meta
                    double progresso = 0;
                    if (objetivoMeta > 0) {
                        progresso = (guardadoMeta / objetivoMeta) * 100;
                    }

                    // Atualiza o status caso a meta já tenha sido alcançada
                    String status = "Em progresso";
                    if (objetivoMeta > 0 && guardadoMeta >= objetivoMeta) {
                        status = "Alcançada!";
                    }
// Exibe o relatório completo na tela
                    System.out.println("\n==========================================");
                    System.out.println("          EXTRATO GERAL DA CONTA          ");
                    System.out.println("==========================================");
                    System.out.println("Total de Entradas: R$ " + totalReceitas);
                    System.out.println("------------------------------------------");
                    System.out.println("HISTÓRICO DE SAÍDAS:");
                    if (historicoDespesas.equals("")) {
                        System.out.println(" - Nenhum pagamento registrado até o momento");
                    } else {
                        System.out.print(historicoDespesas);
                    }
                    System.out.println("Total de Saídas: R$ " + totalDespesas);
                    System.out.println("------------------------------------------");
                    System.out.println("OBJETIVO ATUAL: " + nomeMeta);
                    System.out.println(" - Valor Total: R$ " + objetivoMeta);
                    System.out.println(" - Total Reservado: R$ " + guardadoMeta);
                    System.out.println(" - Falta Juntar: R$ " + restante);
                    System.out.println(" - Percentual Concluído: " + progresso + "%");
                    System.out.println(" - Situação: " + status);
                    System.out.println("------------------------------------------");
                    System.out.println("SALDO LIVRE EM CONTA: R$ " + saldo);
                    System.out.println("==========================================");

                    if (opcao == 6) {
                        System.out.println("Aplicação finalizada. Até logo!");
                    }
                    break;

                default:
                    System.out.println("Opção não reconhecida! Escolha um número entre 1 e 6.");
                    break;
            }

            // Aguarda o usuário pressionar ENTER antes de limpar a tela e voltar ao menu
            if (opcao != 6) {
                System.out.print("\nAperte ENTER para retornar ao menu principal...");
                scanner.nextLine();
            }
        }

        // Encerra o leitor de entrada
        scanner.close();
    }
}
