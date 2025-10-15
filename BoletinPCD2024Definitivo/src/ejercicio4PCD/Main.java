package ejercicio4PCD;
import messagepassing.*;


public class Main {

	public static final int NUM_COMPRADORES = 30;  

	public static void main(String[] args) {
		MailBox cajaYtiempo = new MailBox();
		MailBox ocuparA = new MailBox();
		MailBox ocuparB = new MailBox();
		MailBox liberarA = new MailBox();
		MailBox liberarB = new MailBox();
		MailBox solicitaPantalla = new MailBox();
		MailBox liberaPantalla = new MailBox();
		MailBox[] respuestas = new MailBox[NUM_COMPRADORES];
		Comprador[] compradores = new Comprador[NUM_COMPRADORES];
		
		Servidor s = new Servidor(cajaYtiempo, ocuparA, ocuparB, liberarA, liberarB, solicitaPantalla, liberaPantalla, respuestas);
		s.start();
		for(int i = 0; i < NUM_COMPRADORES ; i++) 
			respuestas[i] = new MailBox();
	
		for(int i = 0; i < NUM_COMPRADORES ; i++) 
			compradores[i] = new Comprador(i+1, cajaYtiempo, ocuparA, ocuparB, liberarA, liberarB, solicitaPantalla, liberaPantalla, respuestas[i]);
	
		for(int i = 0; i < NUM_COMPRADORES ; i++) 
			compradores[i].start();
		
	}
}
