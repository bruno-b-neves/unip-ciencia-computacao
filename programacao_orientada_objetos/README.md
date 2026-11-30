# Programação Orientada a Objetos

Caderno de estudos de Bruno Neves para a disciplina de Programação Orientada a Objetos, no 2º semestre de Ciência da Computação da UNIP.

Oito roteiros com os códigos Java desenvolvidos nas atividades, organizados por assunto. No leitor, é possível buscar no texto e nos fontes, copiar os exemplos e baixar cada arquivo Java.

## Roteiros

| Roteiro | Assunto | Conteúdo |
| --- | --- | --- |
| 01 | [Primeiros passos em Java](roteiro01/README.md) | Entrada e saída de dados com Scanner e apresentação do usuário. |
| 02 | [Classes, decisões e repetições](roteiro02/README.md) | Classe Aluno, validação de entradas, médias e menus no terminal. |
| 03 | [Herança e encapsulamento](roteiro03/README.md) | Funcionários, gerentes e estagiários com construtores e métodos de acesso. |
| 04 | [Cadastro de alunos com coleções](roteiro04/README.md) | ArrayList, herança e operações de cadastro e edição de alunos. |
| 05 | [Polimorfismo e sobrecarga](roteiro05/README.md) | Sobrescrita de métodos com animais e cálculo de salários de funcionários. |
| 06 | [Classes abstratas](roteiro06/README.md) | Contrato abstrato de Funcionario, especializações e uso de static e final. |
| 07 | [Tratamento de exceções](roteiro07/README.md) | Validação de idade, divisão e blocos try, catch e finally. |
| 08 | [Threads e sincronização](roteiro08/README.md) | Contagens concorrentes com Thread e Runnable e um contador compartilhado. |

## Compilar e executar

Instale um JDK e abra o terminal na raiz deste repositório. Preserve a pasta `programacao_orientada_objetos`, pois ela corresponde aos pacotes declarados nos programas.

Compile os arquivos em uma pasta temporária:

```sh
mkdir -p /tmp/unip-poo-classes
find programacao_orientada_objetos -name '*.java' -exec javac -encoding UTF-8 -d /tmp/unip-poo-classes {} +
```

Para executar o roteiro de threads, por exemplo:

```sh
java -cp /tmp/unip-poo-classes programacao_orientada_objetos.roteiro08.App
```

Cada capítulo indica sua classe principal. Os aplicativos que usam Scanner aguardam a entrada de dados no terminal.

## Sobre os códigos

Os fontes registram as atividades de estudo e suas versões atuais. Observações sobre o comportamento dos exemplos aparecem nos respectivos capítulos.

[Voltar à biblioteca](../)
