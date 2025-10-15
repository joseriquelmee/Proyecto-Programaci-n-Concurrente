package ejercicio3PCD;

import java.util.Random;

public class Hilo extends Thread{

	private int x;
	private int y;
	private String id;
	Random aux = new Random(); 
	private Maquina maquina;
	private Mesa mesa;
	

	/**
	 * Constructor de la clase.
	 * @param id Identificador de cada cliente.
	 * @param maquina Monitor que modela las máquinas del banco.
	 * @param mesa Monitor que modelas las mesas del banco.
	 */
	public Hilo(String id, Maquina maquina, Mesa mesa) {
		this.id = id;
		this.maquina = maquina;
		this.mesa = mesa;
		this.x = aux.nextInt(10)+1; // 1 - 10
		this.y = aux.nextInt(10)+1; // 1 - 10
	}
	
	
	/** 
	 * Método que modela el paso del cliente por la mesas y méquinas del banco, haciendo uso de los procedimientos del monitor.
	 */
	
	@Override
	public void run() {
		int i = maquina.elegirMaquina();
		
		try {
			Thread.sleep(this.x*1000);
		} catch (InterruptedException e) {
				e.printStackTrace();
			}
		maquina.dejarMaquina(i);
		int aux = mesa.calculaTiempoImprime(i, this.x, this.y,this.id);
		mesa.serAtendido(aux);
		try {
			Thread.sleep(this.y*1000);
		} catch (InterruptedException e) {
				e.printStackTrace();
			}
		mesa.dejarAtendido(aux, this.y);
		
		}
}
