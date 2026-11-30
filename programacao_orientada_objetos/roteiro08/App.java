package programacao_orientada_objetos.roteiro08;

import java.util.Scanner;

public class App {
    private static final int INCREMENTOS_POR_THREAD = 1_000_000;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                exibirMenu();

                // nextLine evita deixar uma quebra de linha pendente no Scanner.
                if (!input.hasNextLine()) {
                    return;
                }

                int opcao;
                try {
                    opcao = Integer.parseInt(input.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Digite uma opção numérica válida.");
                    continue;
                }

                try {
                    switch (opcao) {
                        case 1:
                            executarComThread();
                            break;
                        case 2:
                            executarComRunnable();
                            break;
                        case 3:
                            executarTresThreads();
                            break;
                        case 4:
                            compararContadores();
                            break;
                        case 0:
                            System.out.println("Programa encerrado.");
                            return;
                        default:
                            System.out.println("Opção inválida. Escolha de 0 a 4.");
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Execução interrompida.");
                    return;
                }
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n=== ROTEIRO 8 - THREADS ===");
        System.out.println("1 - Desafio principal: duas contagens com Thread");
        System.out.println("2 - Níveis 1 e 2: Runnable e nomes das threads");
        System.out.println("3 - Níveis 3 e 4: três threads com tempos diferentes");
        System.out.println("4 - Nível 5: contador sem e com sincronização");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void executarComThread() throws InterruptedException {
        Thread t1 = new ContagemThread(1, 10, 300);
        Thread t2 = new ContagemThread(10, 1, 300);

        t1.setName("Crescente");
        t2.setName("Decrescente");

        iniciarEAguardar(t1, t2);
        System.out.println("As duas contagens com Thread terminaram.");
    }

    private static void executarComRunnable() throws InterruptedException {
        Thread t1 = new Thread(new TarefaContagem(1, 10, 300));
        Thread t2 = new Thread(new TarefaContagem(10, 1, 300));

        t1.setName("Thread A");
        t2.setName("Thread B");

        iniciarEAguardar(t1, t2);
        System.out.println("As duas contagens com Runnable terminaram.");
    }

    private static void executarTresThreads() throws InterruptedException {
        Thread t1 = new Thread(new TarefaContagem(1, 10, 200), "Rápida");
        Thread t2 = new Thread(new TarefaContagem(10, 1, 500), "Média");
        Thread t3 = new Thread(new TarefaContagem(1, 10, 800), "Lenta");

        iniciarEAguardar(t1, t2, t3);
        System.out.println("As três contagens terminaram.");
    }

    private static void compararContadores() throws InterruptedException {
        int esperado = 2 * INCREMENTOS_POR_THREAD;
        System.out.println("\nCada thread soma 1.000.000 de vezes.");
        System.out.println("Total esperado em cada teste: " + esperado);

        // Repetimos porque a condição de corrida pode não aparecer em todo teste.
        for (int tentativa = 1; tentativa <= 5; tentativa++) {
            int obtido = executarContador(false);
            System.out.println("Sem sincronização - tentativa " + tentativa
                    + ": " + obtido);
        }

        int sincronizado = executarContador(true);
        System.out.println("Com sincronização: " + sincronizado);
        System.out.println("Sem sincronização, o resultado pode variar ou até coincidir");
        System.out.println("com o esperado. Isso não torna o incremento seguro.");
    }

    private static int executarContador(boolean sincronizar)
            throws InterruptedException {
        // Os dois objetos TarefaIncremento recebem a MESMA instância do contador.
        ContadorCompartilhado contador = new ContadorCompartilhado();

        Thread t1 = new Thread(new TarefaIncremento(
                contador, INCREMENTOS_POR_THREAD, sincronizar), "Incrementador A");
        Thread t2 = new Thread(new TarefaIncremento(
                contador, INCREMENTOS_POR_THREAD, sincronizar), "Incrementador B");

        iniciarEAguardar(t1, t2);
        return contador.getValor();
    }

    private static void iniciarEAguardar(Thread... threads)
            throws InterruptedException {
        // Inicia TODAS antes de esperar, permitindo execução concorrente.
        for (Thread thread : threads) {
            thread.start();
        }

        try {
            for (Thread thread : threads) {
                thread.join();
            }
        } catch (InterruptedException e) {
            for (Thread thread : threads) {
                thread.interrupt();
            }
            throw e;
        }
    }
}
