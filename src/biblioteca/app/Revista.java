package biblioteca.app;

public class Revista extends ItemBiblioteca {
	


	private int numero;
	private int periodicidad;
	
	Revista(int id, String titulo, int anioPublicacion, int numero, int periodicidad) {
		super(id, titulo, anioPublicacion);
		
		this.numero = numero;
		this.periodicidad = periodicidad;
	}
	
	
	
	@Override
	public String obtenerDescripcion() {
		return null;
	}
	



	public int getNumero() {
		return numero;
	}



	public void setNumero(int numero) {
		this.numero = numero;
	}



	public int getPeriodicidad() {
		return periodicidad;
	}



	public void setPeriodicidad(int periodicidad) {
		this.periodicidad = periodicidad;
	}

}
