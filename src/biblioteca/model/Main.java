package biblioteca.model;


import biblioteca.app.*;

public class Main {

	public static void main(String[] args) {
		
		Libro a = new Libro(1,"48 leyes del poder", 1987 , "Nelson Mandela", 333 );
		Libro c = new Libro(3,"Principito",1999,"Juan",121);
		Libro b = new Libro(2," Politica para adultos", 2024,"M.Rajoy",200);
		
		a.setAutor("Albert Einstein");
		b.setAutor("Mariano rajoy");
		c.setAutor("juan");
		
		System.out.println("Informacion" + obtenerDescripcion );
		System.out.println("Numero total de items " + getTotalItems )
	}

}
