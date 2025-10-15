package ejercicio2PCD;

public class Peaton extends Thread {

	private int id;
	private static final int MAX_PEATONES = 10;

	
	/**
	 * Constructor de la clase.
	 * @param id Identificador de peatón.
	 */
	public Peaton(int id) {
		this.id = id;
	}
	
	/**
	 * Método que modela el paso de un peatón por la calzada. Para que un peatón pueda pasar debe ser su turno, que no haya un elemento de otro
	 * tipo cruzando. Además el último peatón que cruce debe comprobar si puede despertar a un elemento del siguiente turno comprobando:  
	 * el turno, si este es el último cruzando y si hay espacio en la calzada. 
	 */
	@Override
	public void run() {
		for(int i = 0; i < 2; i++) {
			try {
				Main.mutex.acquire();
			} catch (InterruptedException e) {};
			if(Main.turno != 1 || Main.nVehiculosNS > 0 || Main.nPeatones > MAX_PEATONES) {
				Main.nPe+=1;
				Main.mutex.release();
				try {
					Main.p.acquire();
				} catch (InterruptedException e) {};
				Main.nPe-=1;
			}
			Main.nPeatones+=1;
			System.out.println("Cruzando peaton: "+id+".");
			if(Main.nPe > 0 && Main.nPeatones < MAX_PEATONES && Main.turno == 1) 
				Main.p.release();
			else Main.mutex.release();
			try {
				Thread.sleep(3000);
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
			try {
				Main.mutex.acquire();
			} catch (Exception e) {};
			Main.nPeatones-=1;
			//
			if(Main.nPe > 0 && Main.nPeatones < MAX_PEATONES && Main.turno == 1) 
				Main.p.release();
			//
			else if(Main.turno == 2 &&Main.nPeatones == 0 && Main.nVEOe > 0)
				Main.EO.release();
			else
				Main.mutex.release();
			if(i == 0) {
				try {
					Thread.sleep(8000); // Simular los 8 segundos en los que el peatón vuelve a cruzar.
				}catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			
		}
	}
	
}
