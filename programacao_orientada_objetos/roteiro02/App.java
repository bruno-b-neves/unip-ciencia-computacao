package programacao_orientada_objetos.roteiro02;

import java.util.Scanner; // Importa a classe Scanner para leitura de dados do usuário

public class App {
    public static void main(String[] args) {
        
        Aluno aluno = new Aluno();                // Cria um objeto da classe Aluno
        Scanner input = new Scanner(System.in); // Cria um objeto Scanner para ler a entrada do usuário

        String nome = aluno.nome; // Acessa o atributo 'nome' do objeto 'aluno'
        int idade = aluno.idade;  // Acessa o atributo 'idade' do objeto 'aluno'
        double nota = aluno.nota; // Acessa o atributo 'nota' do objeto 'aluno'

        System.out.print("Digite o nome do aluno: ");
        nome = input.nextLine(); // Lê o nome do aluno digitado pelo usuário        
        
        // Ampliação do Desafio 01: Exibe a idade do aluno maior que 0 até a idade digitada, mas apenas os números pares
        // Repete a leitura enquanto idade for inválida (menor que zero)
        do {
            System.out.print("Digite a idade do aluno: ");
            idade = input.nextInt(); // Lê a idade do aluno digitada pelo usuário

            if (idade <= 0) {
                System.out.println("A idade deve ser maior que zero.");
            }
        } while (idade <= 0); // Continua pedindo a idade enquanto for menor ou igaual que zero

        // Ampliação do Desafio 02: Exibe a situação do aluno com base na nota digitada não apresenta nota negativa
        // Repete a leitura enquanto nota for inválida (menor que zero)
        do {   
            System.out.print("Digite a nota do aluno: ");
            nota = input.nextDouble(); // Lê a nota do aluno digitada pelo usuário


            if (nota < 0) {
                System.out.println("A nota não pode ser negativa.");
            }
        } while (nota < 0); // Continua pedindo a inota enquanto for menor que zero
        
        System.out.println("\nNome: " + nome); // Adiciona uma linha em branco para melhor formatação da saída

        // Verifica se o aluno é maior de idade
        if (idade >= 18) {
            System.out.println("Maior de idade: Sim");
        } else {
            System.out.println("Maior de idade: Não");
        }

        // Verifica a situação do aluno com base na nota
        if (nota >= 7) {
            System.out.println("Situação: Aprovado.");
        } else if (nota >= 5) {
            System.out.println("Situação: Recuperação.");
        } else {
            System.out.println("Situação: Reprovado.");
        }

        System.out.println();

        for (int i = 1; i <= idade; i++) {
            System.out.print(i + " "); // Exibe a idade do aluno de 0 até a idade digitada
        }
        
        System.out.println(); // Adiciona uma linha em branco para melhor formatação da saída

        // Ampliação do Desafio 02, 03, 04 e 05: Exibe a idade do aluno de 0 até a idade digitada, mas apenas os números pares
        
        boolean repeat = true; // Variável para controlar o loop de repetição

        while (repeat) { // Desafio 03 - Repetição de controle

            System.out.println("\n1. Verificar Idade");   // Exibe o menu de opções para o usuário
            System.out.println("2. Calcular Média");    // Exibe o menu de opções para o usuário
            System.out.println("3. Verificar Aprovados");    // Exibe o menu de opções para o usuário
            System.out.println("4. Sair");              // Exibe o menu de opções para o usuário

            System.out.print("\nEscolha uma opção: "); // Solicita ao usuário que escolha uma opção do menu

            switch (input.nextInt()) { // Lê a opção escolhida pelo usuário e executa o bloco correspondente
                case 1: // Desafio 3 - Verifica se o aluno é maior de idade
                    int alunoIdade = aluno.idade; // Acessa o atributo 'idade' do objeto 'aluno'

                    do {
                        System.out.print("Idade do aluno: "); // Exibe a idade do aluno
                        alunoIdade = input.nextInt(); // Lê a idade do aluno digitada pelo usuário

                        if (alunoIdade <= 0) {
                            System.out.println("A idade deve ser maior que zero.");
                        }
                    } while (alunoIdade <= 0); // Continua exibindo a idade enquanto for menor ou igual a zero

                    if (alunoIdade >= 18) {
                        System.out.println("Maior de idade: Sim"); // Exibe se o aluno é maior de idade
                    } else {
                        System.out.println("Maior de idade: Não"); // Exibe se o aluno não é maior de idade
                    }

                    break;
                case 2: // Desafio 4 - Loop para ler as notas do aluno a partir da entrada do usuário
                    double soma = 0; // Variável para armazenar a soma das notas
                    double nota2 = aluno.nota;

                    do {
                        if (nota2 < 0) {
                            System.out.println("A nota deve ser maior ou igual a zero.");
                        }
                    } while (nota2 < 0); // Continua exibindo a nota enquanto for menor que zero

                    for (int i = 1; i <= 4; i++) { // Loop para ler as 4 notas do aluno a partir da entrada

                        System.out.print("Digite a nota " + i + ": "); // Solicita ao usuário que digite a nota
                        nota2 = input.nextDouble(); // Lê a nota digitada pelo usuário

                        if (nota2 >= 0 && nota2 <= 10) { // Verifica se a nota está dentro do intervalo válido
                            soma += nota2; // Adiciona a nota à soma total
                        } else {
                            System.out.println("Nota inválida. Digite uma nota entre 0 e 10."); // Informa ao usuário que a nota é inválida
                            i--; // Decrementa o contador para repetir a leitura da nota
                        }
                    }

                    Double resultadoMedia = soma / 4; // Calcula a média das notas
                    System.out.println("\nMédia do aluno: " + resultadoMedia); // Exibe a média do aluno
                    
                    break;
                case 3: // Desafio 5 -  Criar Sistema que leia 5 alunos e mostre o total de aprovados
                    String nomeAluno = aluno.nome; // Acessa o atributo 'nome' do objeto 'aluno'
                    
                    int aprovados = 0; // Variável para contar o número de alunos aprovados
                    input.nextLine(); // Limpa o buffer do Scanner para evitar problemas na leitura de strings

                    for (int i = 1; i <= 5; i++) { // Loop para ler os dados de 5 alunos
                        double somaNotas = 0; // Variável para armazenar a soma das notas do aluno

                        System.out.print("Digite o nome do aluno " + i + ": "); // Solicita ao usuário que digite o nome do aluno
                        nomeAluno = input.nextLine(); // Lê o nome do aluno digitado pelo usuário
                        
                        for (int j = 1; j <= 4; j++) { // Loop para ler as 4 notas do aluno
                            double notaAluno;

                            do {
                                System.out.print(
                                    "Digite a nota " + j + " do aluno " + nomeAluno + ": "
                                );
                                notaAluno = input.nextDouble();
                                if (notaAluno < 0 || notaAluno > 10) {
                                    System.out.println(
                                        "Nota inválida. Digite uma nota entre 0 e 10."
                                    );
                                }
                            } while (notaAluno < 0 || notaAluno > 10);
                            
                            somaNotas += notaAluno;
                        }

                        input.nextLine(); // Limpa o buffer do Scanner para evitar problemas na leitura de strings

                        double mediaAluno = somaNotas / 4;
                        System.out.println("Média de " + nomeAluno + ": " + mediaAluno);

                        if (mediaAluno >= 7) {
                            aprovados++;
                        }
                    }

                    System.out.println("Total de alunos aprovados: " + aprovados); // Exibe o total de alunos aprovados

                    break;
                case 4:
                    repeat = false; // Altera a variável de controle para sair do loop
                    System.out.println("Saindo..."); // Informa ao usuário que o programa está saindo
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente."); // Informa ao usuário que a opção escolhida é inválida

            }
        }
    
        input.close(); // Fecha o objeto Scanner para liberar recursos
    }
}
