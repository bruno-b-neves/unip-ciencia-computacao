package programacao_orientada_objetos.roteiro03;

import java.util.Scanner; // Importa a classe Scanner para ler a entrada do usuário

public class App { // Classe principal do programa
    public static void main(String[] args) { // Método principal do programa, que é o ponto de entrada da aplicação
        boolean repeat = true; // Variável para controlar o loop do menu de opções
        Scanner entrada = new Scanner(System.in); // Cria um objeto Scanner para ler a entrada do usuário

        while (repeat) { // Loop para exibir o menu de opções enquanto a variável repeat for verdadeira
            System.out.println("\nMenu de Opções:");        // Exibe o menu de opções
            System.out.println("1. Cadastrar Gerente");     // Exibe a opção para cadastrar um gerente
            System.out.println("2. Cadastrar Estagiário");  // Exibe a opção para cadastrar um estagiário
            System.out.println("3. Sair");                  // Exibe a opção para sair do programa
            System.out.print("Escolha uma opção: ");        // Solicita ao usuário que escolha uma opção do menu

            switch (entrada.nextInt()) { // Lê a opção escolhida pelo usuário e executa o bloco de código correspondente
                case 1: // Caso o usuário escolha a opção 1, para cadastrar um gerente
                    
                System.out.print("Digite o nome do gerente: ");
                    String nomeGerente = entrada.next();
                    System.out.print("Digite o salário do gerente: ");
                    double salarioGerente = entrada.nextDouble();
                    System.out.print("Digite o bônus do gerente: ");
                    double bonusGerente = entrada.nextDouble();

                    Gerente gerente = new Gerente(nomeGerente, salarioGerente, bonusGerente);       // Cria um objeto do tipo Gerente com os dados fornecidos pelo usuário
                    System.out.println("\nDados do Gerente:");                                      // Exibe uma mensagem indicando que os dados do gerente serão exibidos
                    System.out.println("Salário com bônus: " + gerente.calcularSalarioComBonus());  // Calcula e exibe o salário total do gerente, incluindo o bônus
                    gerente.exibirDados();                                                          // Chama o método exibirDados do objeto gerente para exibir o nome, o salário e o bônus do gerente
                    
                    break;
                case 2: // Caso o usuário escolha a opção 2, para cadastrar um estagiário
                    
                    System.out.print("Digite o nome do estagiário: ");
                    String nomeEstagiario = entrada.next();
                    System.out.print("Digite o salário do estagiário: ");
                    double salarioEstagiario = entrada.nextDouble();
                    System.out.print("Digite o curso do estagiário: ");
                    String cursoEstagiario = entrada.next();
                    System.out.print("Digite o semestre do estagiário: ");
                    int semestreEstagiario = entrada.nextInt();
                    System.out.print("Digite o tempo de contrato do estagiário (em meses): ");
                    int tempoContratoEstagiario = entrada.nextInt();

                    Estagiario estagiario = new Estagiario(nomeEstagiario, salarioEstagiario, cursoEstagiario, semestreEstagiario, tempoContratoEstagiario); // Cria um objeto do tipo Estagiário com os dados fornecidos pelo usuário
                    System.out.println("\nDados do Estagiário:");   // Exibe uma mensagem indicando que os dados do estagiário serão exibidos
                    estagiario.exibirDados();                       // Chama o método exibirDados do objeto estagiário para exibir o nome, o salário, o curso, o semestre e o tempo de contrato do estagiário
                    
                    break;
                case 3: // Caso o usuário escolha a opção 3, para sair do programa
                    System.out.println("Saindo do programa...");    // Exibe uma mensagem indicando que o programa está sendo encerrado
                    repeat = false;                                 // Altera a variável repeat para false, encerrando o loop do menu de opções
                    
                    break; // Encerra o bloco de código do case 3
                default:
                    System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
            }
        }
        
        // Cria um objeto do tipo Gerente e exibe seus dados
        System.out.println("Dados do Gerente:"); // Exibe uma mensagem indicando que os dados do gerente serão exibidos
        
        // Cria um objeto do tipo Gerente
        Gerente gerente = new Gerente("João", 3000.0, 100.0); 
        
        // O método exibirDados do objeto, gerente é chamado para exibir o nome, 
        // o salário e o bônus do gerente
        gerente.exibirDados();
        
        // Cria um objeto do tipo Estagiário e exibe seus dados
        System.out.println("\nDados do Estagiário:");

        // Cria um objeto do tipo Estagiário
        Estagiario estagiario = new Estagiario("Bruno", 1650.0, "Engenharia de Software", 5, 12);
        
        // O método exibirDados do objeto, estagiário é chamado para exibir o nome, 
        // o salário, o curso, o semestre e o tempo de contrato do estagiário
        estagiario.exibirDados();

        entrada.close();
    }
}
