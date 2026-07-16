
public class Main {
	public static void main(String[] args) {
		Manga manga1 = new Manga("Sebas y las ardillas", "Sebita", 15, 5, 2, "Lui");
		Manga manga2 = new Manga("Marian y los 3 mosqueteros", "Marianito", 12, 6, 3, "Lui");
		
		AudioLibro audioLibro1 = new AudioLibro("El diario de Luis", "Luis", 11, 3, 104, "Lui");
		AudioLibro audioLibro2 = new AudioLibro("Las aventuras de Alegria", "Alegria", 13, 5, 123, "Alegria");
		
		manga2.prestamo();
		manga1.prestamo();
		manga1.devolucion();
		manga1.prestamo();
		audioLibro1.devolucion();
		audioLibro2.prestamo();
		manga1.prestamo();
		audioLibro1.devolucion();
		audioLibro2.prestamo();
		audioLibro1.devolucion();
		
		
		manga1.setAutor("Sebas");
		manga2.setTitulo("Marianito y los 3 mosqueteros");
		
		audioLibro1.setDuracion(108);
		audioLibro2.setNarrador("Alegriaaa");
		
		System.out.println("DATOS DEL LIBRO 1");
		System.out.println(manga1.mostrarDatos());	
		
		System.out.println("DATOS DEL LIBRO 2");
		System.out.println(manga2.mostrarDatos());	
		
		System.out.println("DATOS DEL AUDIOLIBRO 1");
		System.out.println(audioLibro1.mostrarDatos());	
		
		System.out.println("DATOS DEL AUDIOLIBRO 2");
		System.out.println(audioLibro2.mostrarDatos());	
	}
}
