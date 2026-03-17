package biblioteca.app;

public class Autor extends ItemBiblioteca {
	

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	private String nombre;
	private String nacionalidad;
	
	Autor(int id, String titulo, int anioPublicacion, String nombre,String nacionalidad) {
		super(id, titulo, anioPublicacion);
		this.nacionalidad = nacionalidad;
		this.nombre = nombre;
	}

	public Autor() {
	}

	public void Autor() {
	}

	@Override
	public String obtenerDescripcion() {
		return null;
	}
	
	Autor[] autores = {
		    new Autor(),
		    new Autor(),
		    new Autor()
		};


	
}
