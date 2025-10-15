package ejercicio3PCD;


public class main {
	public static final int NUMERO_HILOS = 50;
	public static void main(String[] args) {
		
		Thread[] Hilo = new Hilo[NUMERO_HILOS];
		Maquina maquina = new Maquina(3);
		Mesa mesa = new Mesa(4);
		
		for(int i = 0; i < NUMERO_HILOS; i++) {
			int aux = i+1;
			Hilo[i] = new Hilo("Hilo "+aux,maquina,mesa);
		}
		for(int i = 0; i < NUMERO_HILOS; i++) {
			Hilo[i].start();
		}
	}
	
}
