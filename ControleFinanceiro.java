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

