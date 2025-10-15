package ejercicio1;

public class main {

	static int[] array1 = new int [110]; 
	static int[] array2 = new int [10]; 

	
	public static void main(String[] args) {
		Thread generador = new generadorNumeros("Generador");
		Thread[] procesosConsumidores = new procesoConsumidor[100];
		
		for(int i = 0; i < 10; i++) {
			int aux = i+1;
			procesosConsumidores[i] = new procesoConsumidor("Hilo "+aux, i*11, i*11+10, i);
		}
		
		Thread sumador = new procesoSumador("Sumador");
		
		generador.start();
		try {
			generador.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		for(int i = 0; i < 10 ; i++ ) {
			procesosConsumidores[i].start();
		}

		try {
			for(int i = 0; i < 10 ; i++ ) {
				procesosConsumidores[i].join();
			}


		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		sumador.start();
	}
	
}
