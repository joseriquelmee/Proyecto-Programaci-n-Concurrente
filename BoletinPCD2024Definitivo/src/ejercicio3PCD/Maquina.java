package ejercicio3PCD;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Maquina {
	private int n; // Numero de maquinas
	private int usadas; // Maquinas en uso
	private boolean [] maquinas; 
	private ReentrantLock l = new ReentrantLock(true);
	private Condition cond = l.newCondition();
	
	/**
	 * Constructor de la clase.
	 * @param n Número de máquinas disponibles en el banco.
	 */
	public Maquina(int n) {
		this.n = n;
		this.usadas = 0;
		this.maquinas = new boolean[n];
		for(int i = 0 ; i < this.n ; i++)
			maquinas[i] = false;
	}

	/**
	 * Procedimiento del monitor que va asignando a cada cliente la máquina que puede  utilizar. El metodo va actualizando que máquinas se van quedando
	 * ocupadas. Si todas las máquinas están ocupadas duerme al hilo hasta que una máquina vuelva a estar disponible.
	 * @return Número de máquina libre que puede ser utilizada por el cliente. 
	 */
	public int elegirMaquina() {
		l.lock();
		try {
			while(usadas == 3) {
				try {
						cond.await();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
	
			}
			usadas++;
			int i = 0;
			while(maquinas[i]) i++;
			maquinas[i] = true;
			return i;
		} finally {
			l.unlock();
		}
	}
	
	/** Procedimiento del monitor  va actualizando que máquinas se van quedando libres. Además, cada vez que se queda una libre despierta a 
	 * un cliente, dormido en el procedimiento anterior.
	 * @param maquina Máquina que el cliente deja libre.
	 */
	public void dejarMaquina(int maquina) {
		l.lock();
		try {
			maquinas[maquina] = false;
			usadas--;
			cond.signal();
		} finally {
			l.unlock();
		}
	}
	
	
}
