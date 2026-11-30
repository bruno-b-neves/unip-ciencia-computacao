package programacao_orientada_objetos.roteiro08;

public class ContadorCompartilhado {
    private int valor = 0;

    // Versão propositalmente sem proteção para demonstrar a condição de corrida.
    public void incrementarSemSincronizacao() {
        valor++;
    }

    // Uma thread de cada vez pode executar este método na mesma instância.
    public synchronized void incrementarComSincronizacao() {
        valor++;
    }

    // No App, a leitura só ocorre depois de join() em todas as threads.
    public int getValor() {
        return valor;
    }
}
