package programacao_orientada_objetos.roteiro08;

// Nível 1: a classe representa a tarefa que será entregue a uma Thread.
public class TarefaContagem implements Runnable {
    private final int inicio;
    private final int fim;
    private final long intervalo;

    public TarefaContagem(int inicio, int fim, long intervalo) {
        this.inicio = inicio;
        this.fim = fim;
        this.intervalo = intervalo;
    }

    @Override
    public void run() {
        int passo = inicio <= fim ? 1 : -1;

        for (int numero = inicio;
             passo > 0 ? numero <= fim : numero >= fim;
             numero += passo) {

            String nome = Thread.currentThread().getName();
            System.out.println(nome + ": " + numero);

            try {
                Thread.sleep(intervalo);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
