package org.cuatrovientos.EjercicioTaquillaAsier;

import java.util.Random;

public class Taquilla implements Runnable{
	private int id;
	private ColaClientes colaclientes;
	Random rnd = new Random();
	
	public Taquilla(int id) {
		super();
		this.id = id;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
	try {
				
				boolean taquillaAbierta = true;
				
			
				while (taquillaAbierta) {
				
					Cliente clienteConEntrada = this.colaclientes.recuperarSiguienteCliente();
					if (clienteConEntrada != null) {
	
						
						Configuracion.NUM_ASIENTOS -= 1;
						Thread.sleep(rnd.nextLong(Configuracion.MINIMO_TIEMPO_VENTA_MILLIS, Configuracion.MAXIMO_TIEMPO_VENTA_MILLIS));
						
						this.colaclientes.finalizadoCliente(clienteConEntrada);
						
					}
					
				}
				
			}
			catch (Exception generalException) {
				System.out.println(generalException);
				Thread.currentThread().interrupt();
			}
	}
	
	public void asignarCola(ColaClientes cola) {
		this.colaclientes = cola;
	}
	
}
