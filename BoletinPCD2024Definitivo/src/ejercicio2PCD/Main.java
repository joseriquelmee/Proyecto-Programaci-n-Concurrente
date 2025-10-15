package ejercicio2PCD;

import java.util.Iterator;
import java.util.concurrent.Semaphore;

public class Main {

	
	public static int nPe = 0, nVNSe = 0, nVEOe = 0, turno = 0;
	public static int nVehiculosNS = 0, nVehiculosEO = 0, nPeatones = 0;
	public static int calzada = 0;
	public static Semaphore mutex = new Semaphore(1);
	public static Semaphore NS = new Semaphore(0);
	public static Semaphore EO = new Semaphore(0);
	public static Semaphore p = new Semaphore(0);
	
	public static void main(String[] args) {
		
		CambiaTurno cambia = new CambiaTurno();
		Vehiculo[] vehiculos = new Vehiculo[50];
		Peaton[] peatones = new Peaton[100];
		for(int i = 0; i<50;i++)
			vehiculos[i] = new Vehiculo(i+1);
		for(int i = 0; i < 100; i++) {
			peatones[i] = new Peaton(i+1);
		}

		cambia.start();
		for(int i = 0; i < 100; i++) {
			peatones[i].start();
		}
		for (int i = 0; i < 50; i++) {
			vehiculos[i].start();;
		}
		
	}
	
}
