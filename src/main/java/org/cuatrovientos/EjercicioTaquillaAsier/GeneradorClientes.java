package org.cuatrovientos.EjercicioTaquillaAsier;

import java.util.Random;

public class GeneradorClientes implements Runnable{
	
	private ColaClientes cola; 
	private Random rnd = new Random();
	private long timestampInicio = 0;

	public GeneradorClientes() {
		super();
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		timestampInicio = System.currentTimeMillis();
		int numeroCliente = 0;
		try {
			
			while (System.currentTimeMillis() - timestampInicio < Configuracion.DURACION_APERTURA_MILLIS) {
				numeroCliente++;
				this.cola.agregarCliente(new Cliente(numeroCliente));

				Thread.sleep(rnd.nextLong(Configuracion.MINIMO_INTERVALO_LLEGADA_MILLIS,
						Configuracion.MAXIMO_INTERVALO_LLEGADA_MILLIS));
			}
		} catch (InterruptedException e) {
	
			Thread.currentThread().interrupt();
		} catch (Exception e) {
			System.err.println(" Error inesperado: " + e);
			e.printStackTrace();
		}
	}
	
	public void asignarCola(ColaClientes cola) {
		this.cola = cola;
	}
}
