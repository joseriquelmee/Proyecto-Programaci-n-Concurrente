package ejercicio3PCD;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Mesa {

	private int n; // Numero de mesas
	private int [] tiempos; // Array que guarda tiempo de cada mesa
	private boolean [] mesas;
	private ReentrantLock l = new ReentrantLock(true);
	private Condition [] condiciones;
	
	/**
	 * Constructor de la clase.
	 * @param n Número de mesas disponibles en el banco.
	 */
	public  Mesa(int n) {
		this.n = n;
		tiempos = new int[n];
		mesas = new boolean[n];
		condiciones = new Condition [n];
		for(int i = 0; i <n ; i++) {
			condiciones[i] = l.newCondition();
			tiempos[i] = 0;
			mesas[i] = false;
		}
	}
	
	/**
	 * Procedimiento del monitor que calcula el menor tiempo de espera en la mesa, actualizado en el array tiempos, y guarda la mesa
	 * con menor tiempo de espera. Posteriormente, imprime el mensaje por pantalla, aumenta en el aray tiempos en tiempo que tardará el cliente
	 * que se encuentra dentro del procedimiento y devuelve la mesa en la que será atendido. 
	 * @param maquinaAnterior Máquina en la cual ha sido atendido el cliente.
	 * @param X Tiempo que el cliente tarda en solicitar el servicio en la máquina.
	 * @param Y Tiempo que el cliente tarda en ser atendido en la mesa.
	 * @param id Identificador del cliente que será atendido en la mesa.
	 * @return
	 */
	public int calculaTiempoImprime(int maquinaAnterior, int X, int Y, String id) {
		l.lock();
		try {
		int min = tiempos[0];
		int mesa = 0;
		for(int i = 1; i < n; i++) {
			if(tiempos[i] < min) {
				min = tiempos[i];
				mesa = i;
			}
		}
		System.out.println("---------------------------------");
		System.out.println("“Cliente "+id+" ha solicitado su servicio en la máquina:"+(maquinaAnterior+1));
		System.out.println("Tiempo en solicitar el servicio: "+X+" segundos.");
		System.out.println("Será atenido en la mesa: "+(mesa+1));
		System.out.println("Tiempo en la mesa: "+Y);
		System.out.println("Tiempo de espera en la mesa1= "+tiempos[0]+", mesa2= "+tiempos[1]+ " , mesa3= "+tiempos[2]+" , mesa4= "+tiempos[3]);
		tiempos[mesa] = min +Y;
		return mesa;
		} finally {
			l.unlock();
		}
	}
	
	/**
	 * Proccedimiento del monitor que espera a que sea su turno en la mesa asignada. Una vez que sea su turno, ocupa la mesa, modelado con
	 * el array mesas.
	 * @param mesa Número de mesa en la que será atendido el cliente.
	 */
	public void serAtendido(int mesa) {
		l.lock();
		try {
		while(mesas[mesa] == true) {
			try {
			condiciones[mesa].await();
			} catch ( InterruptedException e) {
				e.printStackTrace();
			}
		}
		mesas[mesa] = true;
		} finally {
			l.unlock();
		}
	}
	
	/**
	 * Metódo que libera la mesa en la que el cliente ha sido atendido y actualiza el tiempo de espera de la mesa en la que el cliente
	 * ha sido atendido. Además, despierta al cliente al cual le toca ser atendido.
	 * @param mesa Mesa en la que ha sido atendido el cliente.
	 * @param Y Tiempo que ha tardado el cliente en ser atendido.
	 */
	public void dejarAtendido(int mesa, int Y) {
		l.lock();
		try {
			mesas[mesa] = false;
			tiempos[mesa]-= Y;
			condiciones[mesa].signal();
		} finally {
			l.unlock();
		}
	}
	
	
	
	
	
	
}
