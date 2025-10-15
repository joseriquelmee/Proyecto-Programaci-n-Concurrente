package ejercicio4PCD;
import java.util.Random;

import messagepassing.CommunicationScheme;
import messagepassing.MailBox;
import messagepassing.Selector;
public class Servidor extends Thread{

	private boolean cajaA, cajaB, pantalla;
	private Selector s;
	private Random r;
	private MailBox cajaYtiempo;
	private MailBox ocuparA;
	private MailBox ocuparB;
	private MailBox liberarA;
	private MailBox liberarB;
	private MailBox solicitaPantalla;
	private MailBox liberaPantalla;
	private MailBox[] respuestas;
	
	/**
	 * Constructor de la clase.
	 * @param cajaYtiempo Buzón para recibir la solicitud del uso de una caja.
	 * @param ocuparA Buzón para recibir la solicitud de ocupar la caja A.
	 * @param ocuparB Buzón para recibir la solicitud de ocupar la caja B.
	 * @param liberarA Buzón para recibir la solicitud de liberar la caja A.
	 * @param liberarB Buzón para recibir la solicitud de liberar la caja B.
	 * @param solicitaPantalla Buzón para recibir la solicitud de imprimir por pantalla.
	 * @param liberaPantalla Buzón para recibir que la impresión por pantalla ha finalizadp.
	 * @param respuestas Array de buzones donde se enviarán las respuestas a las solicitudes de los clientes.
	 */
	
	
	public Servidor(MailBox cajaYtiempo, MailBox ocuparA, MailBox ocuparB,
					MailBox liberarA, MailBox liberarB, MailBox solicitaPantalla, MailBox liberaPantalla, MailBox[] respuestas) {
		this.cajaYtiempo =  cajaYtiempo;
		this.ocuparA = ocuparA;
		this.ocuparB = ocuparB;
		this.liberarA = liberarA;
		this.liberarB = liberarB;
		this.solicitaPantalla = solicitaPantalla;
		this.liberaPantalla = liberaPantalla;
		this.respuestas = respuestas;
		r = new Random();
		cajaA = true;
		cajaB = true;
		pantalla = true;
		s = new Selector();
		s.addSelectable(cajaYtiempo, false);
		s.addSelectable(ocuparA, false);
		s.addSelectable(ocuparB, false);
		s.addSelectable(liberarA, false);
		s.addSelectable(liberarB, false);
		s.addSelectable(solicitaPantalla, false);
		s.addSelectable(liberaPantalla, false);
	}
	/**
	 * Método que modela un servidor que atiende a los clientes del supermercado. Cuando recibe la solicitud les informa de su tiempo
	 * estimado de compra y de la caja que usarán. Además les permite ocupar y liberar ambas cajas, asegurando que solo se atienda a un
	 * cliente a la vez mediante el uso de los booleanos "cajaA" y "cajaB". También asegura el acceso a la pantalla en exclusión mutua mediante
	 * el uso del booleano "pantalla". El servidor siempre sabrá a que buzón del array respuestas debe responder, ya que este recibe de los
	 * clientes el indice del buzón del array respuestas donde el cliente espera la respuesta. 
	 */
	/**
	 *
	 */
	@Override
	public void run() {
		while(true) {
			int indice;
			cajaYtiempo.setGuardValue(true);
			ocuparA.setGuardValue(cajaA);
			ocuparB.setGuardValue(cajaB);
			liberarA.setGuardValue(!cajaA);
			liberarB.setGuardValue(!cajaB);
			solicitaPantalla.setGuardValue(pantalla);
			liberaPantalla.setGuardValue(!pantalla);
			switch (s.selectOrBlock()) {
			case 1:
				indice = (Integer)cajaYtiempo.receive();
				String cadena = "";
				int x = r.nextInt(10)+1;
				if(x >= 5)
					cadena = "1,"+x;
				else
					cadena = "2,"+x;
				respuestas[indice].send(cadena);
				break;
			case 2:
				indice =(Integer) ocuparA.receive();
				cajaA = false;
				respuestas[indice].send("ok");
				break;
			case 3:
				indice =(Integer) ocuparB.receive();
				cajaB = false;
				respuestas[indice].send("ok");		
				break;
			case 4:
				indice = (Integer)liberarA.receive();
				cajaA = true;
				respuestas[indice].send("ok");
				break;
			case 5:
				indice = (Integer)liberarB.receive();
				cajaB = true;
				respuestas[indice].send("ok");
				break;
			case 6:
				indice = (Integer)solicitaPantalla.receive();
				pantalla = false;
				respuestas[indice].send("ok");
				break;
			case 7:
				indice =(Integer) liberaPantalla.receive();
				pantalla = true;
				respuestas[indice].send("ok");
				break;
				

			default:
				break;
			}


		}
	}
}
