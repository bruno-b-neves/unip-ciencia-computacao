package programacao_orientada_objetos.roteiro08;

public class TarefaIncremento implements Runnable {
    private final ContadorCompartilhado contador;
    private final int quantidade;
    private final boolean sincronizar;

    public TarefaIncremento(ContadorCompartilhado contador,
                           int quantidade, boolean sincronizar) {
        this.contador = contador;
        this.quantidade = quantidade;
        this.sincronizar = sincronizar;
    }

    @Override
    public void run() {
        for (int i = 0; i < quantidade; i++) {
            if (Thread.currentThread().isInterrupted()) {
                return;
            }

            if (sincronizar) {
                contador.incrementarComSincronizacao();
            } else {
                contador.incrementarSemSincronizacao();
            }
        }
    }
}
