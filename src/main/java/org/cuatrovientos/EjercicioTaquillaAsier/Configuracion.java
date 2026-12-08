package org.cuatrovientos.EjercicioTaquillaAsier;

public class Configuracion {
	
	
	private static final int FACTOR_ACELERACION = 1000;

	// Cine
	public static final int NUM_ASIENTOS = 200;
	public static final int NUM_TAQUILLAS = 2;
	public static final long DURACION_APERTURA_MILLIS = (30L * 60 * 1000) / FACTOR_ACELERACION;

	// Taquilla
	public static final long MINIMO_TIEMPO_VENTA_MILLIS = (20L * 1000) / FACTOR_ACELERACION;
	public static final long MAXIMO_TIEMPO_VENTA_MILLIS = (30L * 1000) / FACTOR_ACELERACION;
	public static final long ESPERA_TAQUILLA_MILLIS = 1000L / FACTOR_ACELERACION;

	// Llegada de clientes
	public static final int MINIMO_CLIENTES_MINUTO = 10;
	public static final int MAXIMO_CLIENTES_MINUTO = 15;

	// Clientes por minuto
	public static final long MINIMO_INTERVALO_LLEGADA_MILLIS = (60L * 1000 / MAXIMO_CLIENTES_MINUTO) / FACTOR_ACELERACION;
	public static final long MAXIMO_INTERVALO_LLEGADA_MILLIS = (60L * 1000 / MINIMO_CLIENTES_MINUTO) / FACTOR_ACELERACION;

}
