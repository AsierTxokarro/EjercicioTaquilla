package org.cuatrovientos.EjercicioTaquillaAsier;

import java.util.Random;

public class Taquilla implements Runnable{
	
	private final int id;
	private ColaClientes colaclientes;
	Random rnd = new Random();
	private long timestampInicio = 0;
	
	public Taquilla(int id) {
		super();
		this.id = id;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		timestampInicio = System.currentTimeMillis();
		try {
			while (System.currentTimeMillis() - timestampInicio < Configuracion.DURACION_APERTURA_MILLIS) {

				Cliente clienteAtendido = this.colaclientes.recuperarSiguienteCliente();

				if (clienteAtendido != null) {
					
					Thread.sleep(rnd.nextLong(Configuracion.MINIMO_TIEMPO_VENTA_MILLIS,
							Configuracion.MAXIMO_TIEMPO_VENTA_MILLIS));

					this.colaclientes.finalizadoCliente(clienteAtendido);
					System.out.println("[Taquilla " + id + "] vendió entrada a " + clienteAtendido);
				} else {
					
					Thread.sleep(Configuracion.ESPERA_TAQUILLA_MILLIS);
				}
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} catch (Exception e) {
			System.err.println("[Taquilla " + id + "] Error inesperado: " + e);
			e.printStackTrace();
		}
	}
	
	public void asignarCola(ColaClientes cola) {
		this.colaclientes = cola;
	}
	
}
