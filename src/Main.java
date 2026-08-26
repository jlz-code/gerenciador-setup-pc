import java.util.Scanner;

/**
 * Interface interativa via terminal para configuração e upgrade de PC.
 */
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Computador config = new Computador();
        int opcao;

        do {
            System.out.println("\n=== Gerenciador de Setup de PC ===");
            System.out.println("1. Configurar setup inicial");
            System.out.println("2. Exibir configuração atual");
            System.out.println("3. Realizar upgrade de memória RAM");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextInt();
            entrada.nextLine(); // Limpeza de buffer

            switch (opcao) {
                case 1:
                    System.out.print("Informe o modelo do processador (CPU): ");
                    config.setProcessador(entrada.nextLine());

                    System.out.print("Informe a quantidade inicial de RAM (GB): ");
                    int ramInicial = entrada.nextInt();

                    System.out.print("Informe o valor base investido (R$): ");
                    double precoInicial = entrada.nextDouble();
                    entrada.nextLine();

                    if (config.isRamValida(ramInicial)) {
                        config.setMemoriaRam(ramInicial);
                        config.setPrecoTotal(precoInicial);
                        System.out.println("\n[Sucesso] Configuração inicial registrada!");
                    } else {
                        System.out.println("\n[Aviso] Quantidade de RAM inválida. Use múltiplos binários (ex: 4, 8, 16, 32, 64 GB).");
                    }
                    break;

                case 2:
                    System.out.println("\n=== Configuração Atual ===");
                    System.out.println(config);
                    break;

                case 3:
                    System.out.println("\nRAM atual instalada: " + config.getMemoriaRam() + " GB");
                    System.out.print("Informe a nova quantidade total de RAM desejada: ");
                    int novaRam = entrada.nextInt();
                    entrada.nextLine();

                    if (config.aplicarUpgradeRam(novaRam)) {
                        System.out.println("\n[Sucesso] Upgrade realizado! Nova RAM: " + config.getMemoriaRam() + " GB.");
                        System.out.printf("Novo valor total acumulado: R$ %.2f%n", config.getPrecoTotal());
                    } else {
                        System.out.println("\n[Erro] Upgrade inválido. O novo valor precisa ser superior à RAM atual e seguir potências de 2 (ex: 8, 16, 32, 64 GB).");
                    }
                    break;

                case 4:
                    System.out.println("\nEncerrando o programa...");
                    break;

                default:
                    System.out.println("\n[Erro] Opção inválida. Tente novamente.");
                    break;
            }

        } while (opcao != 4);

        entrada.close();
    }
}