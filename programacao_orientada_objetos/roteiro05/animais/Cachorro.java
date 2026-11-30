package programacao_orientada_objetos.roteiro05.animais;

public class Cachorro extends Animal {
	
	// Tempo de execução (Sobrescrita)	
	@Override
	public void emitirSom() {
		System.out.println("Latido");
	}
}