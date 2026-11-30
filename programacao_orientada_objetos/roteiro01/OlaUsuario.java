package programacao_orientada_objetos.roteiro01; // Declaração do pacote onde a classe OlaUsuario está localizada

import java.util.Scanner;   // Importação da classe Scanner para leitura de dados do usuário

public class OlaUsuario {                           // Classe principal do programa
    public static void main(String[] args) {        // Método principal do programa

        Scanner entrada = new Scanner(System.in);   // Criação do objeto Scanner para leitura de dados do usuário
        System.out.println("Digite seu nome: ");    // Solicitação do nome do usuário
        String nome = entrada.nextLine();           // Leitura do nome do usuário

        // Exibição de mensagem de boas-vindas ao usuário
        System.out.println("Olá " + nome + ", bem-vindo(a) ao mundo da programação em Java!");

        // Ampliação do roteiro: Solicitar idade e curso do usuário
        System.out.println("Qual a sua idade: ");                   // Solicitação da idade do usuário
        String idade = entrada.nextLine();                          // Leitura da idade do usuário

        System.out.println("Qual o seu curso: ");                   // Solicitação do curso do usuário
        String curso = entrada.nextLine();                          // Leitura do curso do usuário

        // Exibição das informações do usuário
        System.out.println("Olá " + nome);                          // Exibição do nome do usuário
        System.out.println("Você tem " + idade + " anos");          // Exibição da idade do usuário
        System.out.println("Bem-vindo(a) ao curso de " + curso);    // Exibição do curso do usuário

        entrada.close(); // Fechamento do objeto Scanner para liberar recursos

    }
}
