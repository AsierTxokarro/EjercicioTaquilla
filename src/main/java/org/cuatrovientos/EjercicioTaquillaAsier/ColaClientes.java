package org.cuatrovientos.EjercicioTaquillaAsier;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class ColaClientes {
	private String nombre;
	private List<Cliente> clientesRecibidos;
	private LinkedList<Cliente> clientesEncolados;
	private List<Cliente> clientesEnCurso;
	private List<Cliente> clientesConEntrada;
	private List<Cliente> clientesSinEntrada;
	private final Semaphore semaforo = new Semaphore(1);
	

	public ColaClientes(String nombre) {
		this.nombre = nombre;
		this.clientesRecibidos = new ArrayList<>();
		this.clientesEncolados = new LinkedList<>();
		this.clientesEnCurso = new ArrayList<>();
		this.clientesConEntrada = new ArrayList<>();
		this.clientesSinEntrada = new ArrayList<>();
	}
	
	public void agregarCliente(Cliente cliente) throws InterruptedException {
		semaforo.acquire();
		try {
			this.clientesRecibidos.add(cliente);
			this.clientesEncolados.add(cliente);
		}finally{
			semaforo.release();
		}
	}
	
	public Cliente recuperarSiguienteCliente() throws InterruptedException {
		semaforo.acquire();
		try {
			if(this.clientesEncolados.isEmpty()) {
				return null;
			}
			int asientosOcupados = this.clientesConEntrada.size() + this.clientesEnCurso.size();
			if(asientosOcupados >= Configuracion.NUM_ASIENTOS) {
				return null;
			}
			Cliente cliente = this.clientesEncolados.removeFirst();
			this.clientesEnCurso.add(cliente);
			return cliente;
		} finally{
			semaforo.release();
		}
		
	}
	
	public void finalizadoCliente(Cliente clienteEntrada) throws InterruptedException {
		
		semaforo.acquire();
		try {
			this.clientesEnCurso.remove(clienteEntrada);
			this.clientesConEntrada.add(clienteEntrada);
		} finally {
			semaforo.release();
		}
		
	}
	
	public void descartarEncolados() throws InterruptedException {
		semaforo.acquire();
		try {
			this.clientesSinEntrada.addAll(this.clientesEncolados);
			this.clientesEncolados.clear();
		} finally {
			semaforo.release();
		}
	}
	public int getNumeroConEntrada() throws InterruptedException {
		semaforo.acquire();
		try {
			return this.clientesConEntrada.size();
		} finally {
			semaforo.release();
		}
	}

	public int getNumeroSinEntrada() throws InterruptedException {
		semaforo.acquire();
		try {
			return this.clientesSinEntrada.size();
		} finally {
			semaforo.release();
		}
	}

	public int getNumeroRecibidos() throws InterruptedException {
		semaforo.acquire();
		try {
			return this.clientesRecibidos.size();
		} finally {
			semaforo.release();
		}
	}

	@Override
	public String toString() {
		semaforo.acquireUninterruptibly();
		try {
			return "ColaClientes [nombre=" + nombre
					+ ", recibidos=" + clientesRecibidos.size()
					+ ", encolados=" + clientesEncolados.size()
					+ ", enCurso=" + clientesEnCurso.size()
					+ ", conEntrada=" + clientesConEntrada.size()
					+ ", sinEntrada=" + clientesSinEntrada.size() + "]";
		} finally {
			semaforo.release();
		}
	}
	
	
}
