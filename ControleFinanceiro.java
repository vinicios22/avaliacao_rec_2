import java.util.Scanner;

public class ControleFinanceiro {
    public static void main(String[] args) {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        Scanner scanner = new Scanner(System.in);

        double saldo = 0;
        double totalReceitas = 0;
        double totalDespesas = 0;
        String historicoDespesas = "";

        String nomeMeta = "Nenhuma meta definida";
        double objetivoMeta = 0;
        double guardadoMeta = 0;

        int opcao = 0;

        while (opcao != 6) {
            // Limpa a tela e posiciona o cursor no topo antes de mostrar o menu
            System.out.print("\033[H\033[2J");
            System.out.flush();

            System.out.println("=== CONTROLE FINANCEIRO ===");
            System.out.println("1 - Adicionar Salário (Receita)");
            System.out.println("2 - Pagar Despesa");
            System.out.println("3 - Configurar Meta Financeira");
            System.out.println("4 - Guardar Dinheiro na Meta");
            System.out.println("5 - Ver Resumo Financeiro");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o ENTER do teclado

            switch (opcao) {
                case 1:
                    System.out.print("Valor da receita: R$ ");
                    double valorReceita = scanner.nextDouble();
                    scanner.nextLine(); // Limpa o ENTER do teclado

                    if (valorReceita <= 0) {
                        System.out.println("saldo insuficiente");

                    } else {
                        valorReceita = valorReceita + saldo + totalReceitas
                        System.out.println("saldo suficiente");


                    }

                    break;
                  
                    // Arrume 1: Verifique se 'valorReceita' é menor ou igual a zero.
                        // Se for, mostre uma mensagem de erro.
                        // Senão, some 'valorReceita' nas variáveis 'saldo' e 'totalReceitas' e avise que deu certo.

                    break;

                case 2:
                    System.out.print("Nome da despesa: ");
                    String nomeDespesa = scanner.nextLine();

                    System.out.print("Valor da despesa: R$ ");
                    double valorDespesa = scanner.nextDouble();
                    scanner.nextLine(); // Limpa o ENTER do teclado

                    // Arrume 2: Faça duas validações antes de pagar:
                        // 1) Se 'valorDespesa' <= 0, avise que o valor é inválido.
                        // 2) Se 'valorDespesa' > 'saldo', avise que o saldo é insuficiente.
                        // Senão (se estiver tudo certo):
                        // - Subtraia 'valorDespesa' do 'saldo'
                        // - Some 'valorDespesa' em 'totalDespesas'
                        // - Adicione na lista: historicoDespesas = historicoDespesas + " - " + nomeDespesa + ": R$ " + valorDespesa + "\n";

                    break;

                case 3:
                    System.out.print("Nome da meta: ");
                    nomeMeta = scanner.nextLine();

                    System.out.print("Valor objetivo da meta: R$ ");
                    double valorMeta = scanner.nextDouble();
                    scanner.nextLine(); // Limpa o ENTER do teclado

                    // Arrume 3: Se 'valorMeta' <= 0, mostre erro.
                        // Senão, guarde 'valorMeta' na variável 'objetivoMeta' e mostre mensagem de sucesso.

                    break;

                case 4:
                    if (objetivoMeta <= 0) {
                        System.out.println("Erro: Configure uma meta primeiro (opção 3).");
                    } else {
                        System.out.print("Valor para guardar na meta: R$ ");
                        double valorGuardar = scanner.nextDouble();
                        scanner.nextLine(); // Limpa o ENTER do teclado

                        // Arrume 4: Valide se 'valorGuardar' <= 0 (erro) ou se 'valorGuardar' > 'saldo' (saldo insuficiente).
                            // Senão:
                            // - Subtraia 'valorGuardar' do 'saldo'
                            // - Some 'valorGuardar' em 'guardadoMeta'
                            // - Verifique se 'guardadoMeta' >= 'objetivoMeta' para dar os parabéns ao usuário!

                    }
                    break;

                case 5: // Arrume 5: Calcule quanto falta para a meta e a porcentagem concluída:

                    break;
                case 6:                    
                    double restante = 0;  // Arrume: Substitua o 0 pelo cálculo: objetivoMeta menos guardadoMeta
                    if (restante < 0) {
                        restante = 0;
                    }

                    double progresso = 0;
                    if (objetivoMeta > 0) {
                        //Arrume: Substitua a linha abaixo pelo cálculo de porcentagem: (guardadoMeta / objetivoMeta) * 100
                        progresso = 0;
                    }

                    String status = "Em andamento";
                    if (objetivoMeta > 0 && guardadoMeta >= objetivoMeta) {
                        status = "Concluída!";
                    }

                    System.out.println("\n==========================================");
                    System.out.println("        RELATÓRIO FINANCEIRO FINAL");
                    System.out.println("==========================================");
                    System.out.println("Receita Total: R$ " + totalReceitas);
                    System.out.println("------------------------------------------");
                    System.out.println("DESPESAS PAGAS:");
                    if (historicoDespesas.equals("")) {
                        System.out.println(" - Nenhuma despesa paga");
                    } else {
                        System.out.print(historicoDespesas);
                    }
                    System.out.println("Total de Despesas: R$ " + totalDespesas);
                    System.out.println("------------------------------------------");
                    System.out.println("META FINANCEIRA: " + nomeMeta);
                    System.out.println(" - Valor Objetivo: R$ " + objetivoMeta);
                    System.out.println(" - Valor Guardado: R$ " + guardadoMeta);
                    System.out.println(" - Valor Restante: R$ " + restante);
                    System.out.println(" - Progresso: " + progresso + "%");
                    System.out.println(" - Status: " + status);
                    System.out.println("------------------------------------------");
                    System.out.println("SALDO DISPONÍVEL EM CONTA: R$ " + saldo);
                    System.out.println("==========================================");

                    if (opcao == 6) {
                        System.out.println("Sistema encerrado.");
                    }
                    break;

                default:
                    System.out.println("Opção inválida! Digite um número de 1 a 6.");
                    break;
            }

            // Pausa a tela antes de limpar para o usuário poder ler o resultado ou relatório
            if (opcao != 6) {
                System.out.print("\nPressione ENTER para voltar ao menu...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}
