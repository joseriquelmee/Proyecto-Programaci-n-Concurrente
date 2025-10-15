package ejercicio1;

import java.util.concurrent.locks.ReentrantLock;

public class procesoConsumidor extends Thread {

	private String id;
	private int inicio;
	private int fin;
	private int indiceArray2;
	private ReentrantLock l=new ReentrantLock();

	
	/**
	 * Constructor de la clase.
	 * @param _id Identificador del proceso consumidor
	 * @param inicio Posición de inicio donde el hilo debe empezar a leer enteros.
	 * @param fin Posición  donde el hilo debe parar de leer enteros.
	 * @param indiceArray2 Posición del array2 donde el hilo guardará el valor de la operación que realice.
	 */
	public procesoConsumidor(String _id, int inicio,int fin, int indiceArray2){
		id=_id;
		this.inicio = inicio;
		this.fin = fin;
		this.indiceArray2 = indiceArray2;
	}
	
	
	// 1-> suma
	// 2-> resta
	// 3-> multiplicacion 
	
	
	/**
	 * Metodo donde el hilo lee los valores del array1 desde su inicio hasta el fin, inicializados en el constructor y va calculando el resultado 
	 * que finalmente guardará en la posición del array2 que se le ha pasado como parámetro en el constructor.
	 * Las operaciones codificados por números enteros que se pueden realizar son:
	 * 1 -> suma
	 * 2 -> resta
	 * 3 -> multiplicacion 
	 */
	public void run(){
	
		int resultado = 0;
		int numero;
		int numero2;
		int operacion;
		
		numero = main.array1[inicio];
		operacion = main.array1[inicio+1];
		numero2 = main.array1[inicio+2];
		switch (operacion) {
		case 1: {
			resultado = numero + numero2;
			break;
		}
		case 2 :{
			resultado = numero - numero2;
			break;
		}			
		default:{
			resultado = numero * numero2;
			break;
		}
			
		}
		
		for(int i = inicio+ 3; i<= fin ; i+=2) {
			operacion = main.array1[i];
			numero = main.array1[i+1];
			switch (operacion) {
			case 1: {
				resultado += numero;
				break;
			}
			case 2 :{
				resultado -= numero;
				break;
			}			
			default:{
				resultado *= numero;
				break;
			}
				
			}
			
		}
		main.array2[indiceArray2] = resultado;
		l.lock();
		try {
			System.out.println(id+": "+resultado);
		} finally {
			l.unlock();
		}
			
	}
	
	
}
