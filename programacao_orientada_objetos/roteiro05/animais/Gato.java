package programacao_orientada_objetos.roteiro05.animais;

public class Gato extends Animal {
	
	// Tempo de execução - (Sobrescrita)
	@Override
	public void emitirSom() {
		System.out.println("Miado");
	}
}
