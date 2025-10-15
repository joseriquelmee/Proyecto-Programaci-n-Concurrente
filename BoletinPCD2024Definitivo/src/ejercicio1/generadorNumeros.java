package ejercicio1;

import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;

public class generadorNumeros extends Thread{
	private ReentrantLock l =new ReentrantLock();

	private String id;
	/**
	 * Constructor de la clase.
	 * @param _id Identificador del generador de números.
	 */
	public generadorNumeros(String _id){
		id=_id;
	}
	/**
	 * Metodo que inicializa el array1 de la clase main con valores aleatorios entre [4-13] y valores entre [1-3] para las posiciones de
	 * array1 donde debe haber un operador.
	 */
	public void run(){
		int operador = 0;
		Random random = new Random (); 
		for(int i = 0; i< 110; i++) {
			if(i % 11 == 0) {
				operador = 0;
			}
			
			if(operador == 0) {
				main.array1[i]= random.nextInt(10)+4; //[4-13]
				operador = 1;
			} else if (operador == 1) {
				main.array1[i]= random.nextInt(3)+1; //[1-3]
				operador = 0;
			}
		}
		//  PRUEBA PARA LA COMPROBACIÓN DEL RESULTADO
		l.lock();
		try {
		for(int i = 0 ; i < main.array1.length; i++) {
			System.out.print(main.array1[i]+" ");
			}
		System.out.println();
		} finally {
			l.unlock();
		}
		// FIN "PRUEBA"
	}
	
}


