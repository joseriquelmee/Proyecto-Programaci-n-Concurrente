package ejercicio2PCD;

public class Vehiculo extends Thread{

	private int id;
	private static final int MAX_VEHICULOS = 4;

	/**
	 * Constructor de la clase.
	 * @param id Identificador del vehículo.
	 */
	public Vehiculo(int id) {
		this.id = id;
	}
	
	/**
	 * Método que modela el paso de un vehículo por la calzada en dirección NS y EO. Para que un vehículo pueda pasar debe ser su turno, 
	 * que no haya un elemento de otro tipo cruzando. Además el último vículo que cruce debe comprobar si puede despertar a un elemento 
	 * del siguiente turno comprobando: el turno, si este es el último cruzando y si hay espacio en la calzada. Primero el vehículo
	 * cruza en dirección NS, después se espera 7 segundos y llega al semáforo EO donde espera a poder cruzar.
	 */
	@Override
	public void run() {
		try {
			Main.mutex.acquire();
		} catch (InterruptedException e) {};
		if(Main.turno != 0 || Main.nVehiculosEO > 0 || Main.nVehiculosNS >= MAX_VEHICULOS) {
			Main.nVNSe+=1;
			Main.mutex.release();
			try {
				Main.NS.acquire();
			} catch (InterruptedException e) {};
			Main.nVNSe-=1;
		}
		Main.nVehiculosNS+=1;
		System.out.println("Cruzando vehiculo: "+id+" Norte-Sur ");
		if(Main.nVNSe > 0 && Main.nVehiculosNS < MAX_VEHICULOS && Main.turno == 0) 
			Main.NS.release(); 
		else Main.mutex.release();
		try {
			Thread.sleep(500);
		}catch (InterruptedException e) {
			e.printStackTrace();
		}
		try {
			Main.mutex.acquire();
		} catch (Exception e) {};
		Main.nVehiculosNS -=1 ;
		
		if(Main.nVNSe > 0 && Main.nVehiculosNS < MAX_VEHICULOS && Main.turno == 0) 
			Main.NS.release();
		else if(Main.turno == 1 && Main.nVehiculosNS == 0 && Main.nPe > 0) 
			Main.p.release();
			else
				Main.mutex.release();
		
		
		try {
			Thread.sleep(7000); // Modela el tiempo desde que ccruza hasta que llega al semaforo EO.
		}catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		
		try {
			Main.mutex.acquire();
		} catch (InterruptedException e) {};
		if(Main.turno != 2 || Main.nPeatones > 0 || Main.nVehiculosEO >= MAX_VEHICULOS) {
			Main.nVEOe+=1;
			Main.mutex.release();
			try {
				Main.EO.acquire();
			} catch (InterruptedException e) {};
			Main.nVEOe-=1;
		}
		Main.nVehiculosEO+=1;
		System.out.println("Cruzando vehiculo: "+id+" Este-Oeste.");
		if(Main.nVEOe > 0 && Main.nVehiculosEO < MAX_VEHICULOS && Main.turno == 2) 
			Main.EO.release();
		else Main.mutex.release();
		try {
			Thread.sleep(500);
		}catch (InterruptedException e) {
			e.printStackTrace();
		}
		try {
			Main.mutex.acquire();
		} catch (Exception e) {};
		Main.nVehiculosEO-=1;
		//
		if(Main.nVEOe > 0 && Main.nVehiculosEO < MAX_VEHICULOS && Main.turno == 2) 
			Main.EO.release();
		//
		else if(Main.turno == 0 && Main.nVehiculosEO == 0 && Main.nVNSe > 0)
			Main.NS.release();
		else
			Main.mutex.release();
		
	}
	
}
