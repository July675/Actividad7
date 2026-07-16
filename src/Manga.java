public class Manga extends Libro //extends MaterialDigital, se esta aplicando la regla "herencia simple" es decir que una clase solo puede tener una clase madre
{
	private int tomo;
	private String ilustrador;
	
	//constructor por defecto
	public Manga() {
    }

	//constructor con parámetros
	public Manga(String titulo, String autor, int ejemplares, int prestados, int tomo, String ilustrador) {
		super(titulo, autor, ejemplares, prestados);
		this.tomo = tomo;
		this.ilustrador = ilustrador;
	}

	public int getTomo() {
		return tomo;
	}

	public void setTomo(int tomo) {
		this.tomo = tomo;
	}

	public String getIlustrador() {
		return ilustrador;
	}

	public void setIlustrador(String ilustrador) {
		this.ilustrador = ilustrador;
	}

	public String mostrarDatos() {
		return "Manga [tomo=" + tomo + ", ilustrador=" + ilustrador + "]";
	}

}
