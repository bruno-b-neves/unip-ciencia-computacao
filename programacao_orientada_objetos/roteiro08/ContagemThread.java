package programacao_orientada_objetos.roteiro08;

// Desafio principal: cria uma thread por meio de herança.
public class ContagemThread extends Thread {
    private final int inicio;
    private final int fim;
    private final long intervalo;

    public ContagemThread(int inicio, int fim, long intervalo) {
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

            System.out.println(getName() + ": " + numero);

            try {
                // A pausa afeta apenas a thread que está executando este método.
                Thread.sleep(intervalo);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
