package ejercicio1;


public class procesoSumador extends Thread{
	
	private String id;
	/**
	 * Constructor de la clase.
	 * @param _id Identificador del proceso sumador
	 */
	public procesoSumador(String _id){
		id=_id;
	}
	/**
	 * Proceso que calcula la suma de los valores almacenados en array2 y la muestra por pantalla.
	 */
	public void run(){
		int res = 0;
		for(int i = 0; i < main.array2.length ; i++) { 
			res += main.array2[i];
		}
		System.out.println("Resultado del sumador: "+res);
	}


}
	
	
