package biblioteca.app;

public abstract class ItemBiblioteca {
	protected int id;
	protected String titulo;
	protected int anioPublicacion;
	
	ItemBiblioteca(int id, String titulo, int anioPublicacion){
		this.anioPublicacion = anioPublicacion;
		this.id = id;
		this.titulo = titulo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getAnioPublicacion() {
		return anioPublicacion;
	}

	public void setAnioPublicacion(int anioPublicacion) {
		this.anioPublicacion = anioPublicacion;
	}
	
	
	public abstract String obtenerDescripcion();

	@Override
	public String toString() {
		return "ItemBiblioteca [id=" + id + ", titulo=" + titulo + ", anioPublicacion=" + anioPublicacion + "]";
	}

	

	
	
	
	
	
	
	
	
}
