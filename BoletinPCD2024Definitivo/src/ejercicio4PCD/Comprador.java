package ejercicio4PCD;
import java.util.Random;

import messagepassing.CommunicationScheme;
import messagepassing.MailBox;

public class Comprador extends Thread {

	private int id;
	private Random r;
	private MailBox cajaYtiempo;
	private MailBox ocuparA;
	private MailBox ocuparB;
	private MailBox liberarA;
	private MailBox liberarB;
	private MailBox solicitaPantalla;
	private MailBox liberaPantalla;
	private MailBox respuestas;
	private int indice;
	
	/**
	 * Constructor de la clase.
	 * @param id Identificador del comprador.
	 * @param cajaYtiempo Buzón para solicitar el uso de una caja.
	 * @param ocuparA Buzón para solicitar ocupar la caja A.
	 * @param ocuparB Buzón para solicitar ocupar la caja B.
	 * @param liberarA Buzón para solicitar liberar la caja A.
	 * @param liberarB Buzón para solicitar liberar la caja B.
	 * @param solicitaPantalla Buzón para solicitar imprimir por pantalla.
	 * @param liberaPantalla Buzón para informar al servidor que ya se ha impreso por pantalla.
	 * @param respuestas Buzón donde se reciven las respuestas a las solicitudes anteriores.
	 */
	public Comprador(int id,MailBox cajaYtiempo, MailBox ocuparA, MailBox ocuparB,
			MailBox liberarA, MailBox liberarB, MailBox solicitaPantalla, MailBox liberaPantalla, MailBox respuestas ) {
		this.id = id;
		this.indice = id-1;
		this.cajaYtiempo =  cajaYtiempo;
		this.ocuparA = ocuparA;
		this.ocuparB = ocuparB;
		this.liberarA = liberarA;
		this.liberarB = liberarB;
		this.solicitaPantalla = solicitaPantalla;
		this.liberaPantalla = liberaPantalla;
		this.respuestas = respuestas;
		r = new Random();

	}
	/**
	 * Metodo que modela el paso por el supermercado.
	 * El orden de las acciones son:
	 * 1 -> El hilo realiza la compra.
	 * 2 -> Solicita al servidor ponerse en una caja y posteriormente recibe la respuesta dle mismo.
	 * 3 -> Realiza el pago en la caja, tardando un tiempo X. Ambos establecidos anteriormente por el servidor.
	 * 4 -> El comprador libera la caja utilizada, informando al servidor.
	 * 5 -> Imprime el mensaje por pantalla. Primero necesita que el servidor le permita el imprimir el mensaje y una vez haya acabado
	 *      debe informar al servidor.
	 */
	@Override
	public void run() {
		for(int i = 0; i < 5; i++){
			// 1-> Realiza la compra
			
			try {
				Thread.sleep(1000*(r.nextInt(5)+1));
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
			// 2 -> Solicita ponerse en una caja
			cajaYtiempo.send(Integer.valueOf(indice));
			Object token = respuestas.receive();
			String aux = token.toString();
			
			// 3-> Realizar pago en la caja
			
			String[] respuesta = aux.split(",");
			int caja = Integer.parseInt(respuesta[0]);
			int tiempo = Integer.parseInt(respuesta[1]);
			String cajaMensaje = "";
			
			switch(caja) {
				case 1:{
					cajaMensaje = "A";
					ocuparA.send(Integer.valueOf(indice));
					respuestas.receive();
					
					try {
						Thread.sleep(tiempo*1000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					// 4 -> Libera la caja
					
					liberarA.send(Integer.valueOf(indice));
					respuestas.receive();
					
					break;
				}
				case 2:{
					
					cajaMensaje = "B";
					ocuparB.send(Integer.valueOf(indice));
					respuestas.receive();
					
					try {
						Thread.sleep(tiempo*1000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					// 4 -> Libera la caja
					
					liberarB.send(Integer.valueOf(indice));
					respuestas.receive();
					
					break;
				}
			
			
			}
			
			solicitaPantalla.send(Integer.valueOf(indice));
			respuestas.receive();
			System.out.println("--------------------------------------------------------------");
			System.out.println("\"Persona "+id+" ha usado la caja "+ cajaMensaje);
			System.out.println("Tiempo de pago = "+tiempo);
			System.out.println("Thread.sleep("+tiempo+")");
			System.out.println("Persona "+id+" liberando la caja "+cajaMensaje+"\"");
			liberaPantalla.send(Integer.valueOf(indice));
			respuestas.receive();
			
			
	
		}
	}
}
