# Roteiro 06 — Classes abstratas

Contrato abstrato de Funcionario, especializações e uso de static e final.

## O exercício

Funcionario passa a ser uma classe abstrata, com métodos de cálculo implementados por Gerente e Desenvolvedor. O exemplo também utiliza salarioBase estático e uma constante de bônus.

Na versão atual, a opção 3 tenta acessar um terceiro funcionário que não foi incluído na lista. Para explorar os cálculos disponíveis, utilize as opções 1 e 2; a opção 0 encerra o aplicativo.

## Executar

Após compilar os fontes conforme a [apresentação do livro](../README.md), execute na raiz do repositório:

```sh
java -cp /tmp/unip-poo-classes programacao_orientada_objetos.roteiro06.empresa.App
```

## Arquivos Java

- [empresa/App.java](empresa/App.java)
- [empresa/Desenvolvedor.java](empresa/Desenvolvedor.java)
- [empresa/Funcionario.java](empresa/Funcionario.java)
- [empresa/Gerente.java](empresa/Gerente.java)

O leitor do site exibe o conteúdo dos arquivos abaixo. Os programas são executados no terminal com o JDK.
