# Roteiro 08 — Threads e sincronização

Contagens concorrentes com Thread e Runnable e um contador compartilhado.

## O exercício

O menu reúne contagens crescentes e decrescentes, nomes de threads, intervalos distintos e comparação de incrementos com e sem sincronização. Todas as threads são iniciadas antes de aguardar sua conclusão com join.

A opção 4 executa cinco tentativas sem sincronização e uma com synchronized. O resultado sem proteção pode variar ou coincidir com o esperado; com sincronização, o total esperado é 2.000.000.

## Executar

Após compilar os fontes conforme a [apresentação do livro](../README.md), execute na raiz do repositório:

```sh
java -cp /tmp/unip-poo-classes programacao_orientada_objetos.roteiro08.App
```

## Arquivos Java

- [App.java](App.java)
- [ContadorCompartilhado.java](ContadorCompartilhado.java)
- [ContagemThread.java](ContagemThread.java)
- [TarefaContagem.java](TarefaContagem.java)
- [TarefaIncremento.java](TarefaIncremento.java)

O leitor do site exibe o conteúdo dos arquivos abaixo. Os programas são executados no terminal com o JDK.
