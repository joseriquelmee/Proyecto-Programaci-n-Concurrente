package ejercicio2PCD;

public class CambiaTurno extends Thread {

	
	/**
	 * Proceso que cambia el turno, valores [1-3], cada 5 segundos. Además cada vez que cambia el turno, comprueba si puede despertar
	 * a algún elemento para evitar la posibilidad de que queden elementos sin pasar esperando a ser despertados por un elemento del turno
	 * anterior sin éxito ya todos los hilos del turno anterior ya han terminado de cruzar.
	 */
	@Override
	public void run() {
		try {
			Main.mutex.acquire();
		} catch (InterruptedException e){};
		System.out.println("Turno "+Main.turno);
		Main.mutex.release();
		while(true) {
			try {
				Thread.sleep(5000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			try {
				Main.mutex.acquire();
			} catch (InterruptedException e){};
			if(Main.turno == 2) Main.turno = 0;
			else 
				Main.turno+=1;
			System.out.println("Turno "+Main.turno);
			if(Main.turno == 2 &&Main.nPeatones == 0 && Main.nVEOe > 0)
				Main.EO.release();
			else if(Main.turno == 1 && Main.nVehiculosNS == 0 && Main.nPe > 0) 
				Main.p.release();
			else if(Main.turno == 0 && Main.nVehiculosEO == 0 && Main.nVNSe > 0)
				Main.NS.release();
			else Main.mutex.release();
			
		}
	
	}
	
	
}
