package org.cuatrovientos.EjercicioTaquillaAsier;

import java.util.ArrayList;
import java.util.List;


public class Cine {

	public static void main(String[] args) {
		
		List<Thread> hilos = new ArrayList<>();
		long timestampInicio = System.currentTimeMillis();
		
		try {
			//Creamos las dos taquillas
			
			ColaClientes cola = new ColaClientes("cola1");
			for(int i = 0; i < Configuracion.NUM_TAQUILLAS; i++) {
				 Taquilla t= new Taquilla(i + 1);
				 t.asignarCola(cola);
				hilos.add(abrirTaquilla(t));
			}
			GeneradorClientes generador = new GeneradorClientes();
			generador.asignarCola(cola);
			hilos.add(generarClientes(generador));
			
			for(Thread h: hilos) {
				h.join();
			}
			cola.descartarEncolados();

			long duracionSimuladaMillis = (System.currentTimeMillis() - timestampInicio) * Configuracion.FACTOR_ACELERACION;

			System.out.println("===== RESULTADOS =====");
			System.out.println("Clientes que llegaron: " + cola.getNumeroRecibidos());
			System.out.println("Vieron la película: " + cola.getNumeroConEntrada());
			System.out.println("Se quedaron sin entrada: " + cola.getNumeroSinEntrada());
			System.out.println("Tiempo simulado: " + (duracionSimuladaMillis / 60000.0) + " minutos");
			System.out.println(cola);
		}
		catch(Exception excepcionMain) {
			System.err.println("Excepcion descontrolada en el hilo general: "+excepcionMain.getMessage()+", Cierro el programa principal");
			excepcionMain.printStackTrace();
			cerrarHilosPendientes(hilos);
		}

	}

	private static Thread abrirTaquilla(Taquilla taqui) {
		
		Thread hiloTaquilla = new Thread(taqui);
		hiloTaquilla.start();
		return hiloTaquilla;
		
	}
private static Thread generarClientes(GeneradorClientes cliente) {
		
		Thread hiloCliente = new Thread(cliente);
		hiloCliente.start();
		return hiloCliente;
		
	}


	private static void cerrarHilosPendientes(List<Thread> hilos) {
		
		for (Thread hilo: hilos) {
			if (hilo != null && hilo.isAlive()) {
				hilo.interrupt();
			}
		}
		
	}
}
