# Roteiro 05 — Polimorfismo e sobrecarga

Sobrescrita de métodos com animais e cálculo de salários de funcionários.

## O exercício

O pacote animais demonstra polimorfismo: referências Animal executam as implementações de Cachorro e Gato. No pacote empresa, os métodos calcularSalario recebem inteiros ou valores decimais, e Gerente aplica um bônus de 10%.

## Executar

Após compilar os fontes conforme a [apresentação do livro](../README.md), execute na raiz do repositório:

```sh
java -cp /tmp/unip-poo-classes programacao_orientada_objetos.roteiro05.empresa.App
java -cp /tmp/unip-poo-classes programacao_orientada_objetos.roteiro05.animais.Main
```

## Arquivos Java

- [animais/Animal.java](animais/Animal.java)
- [animais/Cachorro.java](animais/Cachorro.java)
- [animais/Gato.java](animais/Gato.java)
- [animais/Main.java](animais/Main.java)
- [empresa/App.java](empresa/App.java)
- [empresa/Desenvolvedor.java](empresa/Desenvolvedor.java)
- [empresa/Funcionario.java](empresa/Funcionario.java)
- [empresa/Gerente.java](empresa/Gerente.java)

O leitor do site exibe o conteúdo dos arquivos abaixo. Os programas são executados no terminal com o JDK.
