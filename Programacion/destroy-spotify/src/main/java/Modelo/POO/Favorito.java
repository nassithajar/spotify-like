package Modelo.POO;

public class Favorito {
	private Cliente cliente;
	private Cancion cancion;

	public Favorito() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Favorito(Cliente cliente, Cancion cancion) {
		this.cliente = cliente;
		this.cancion = cancion;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Cancion getCancion() {
		return cancion;
	}

	public void setCancion(Cancion cancion) {
		this.cancion = cancion;
	}

}
