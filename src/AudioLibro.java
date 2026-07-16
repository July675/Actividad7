
public final class AudioLibro extends Libro {
	private int duracion;
	private String narrador;

	public AudioLibro() {
	}

	public AudioLibro(String titulo, String autor, int ejemplares, int prestados, int duracion, String narrador) {
		super(titulo, autor, ejemplares, prestados);
		this.duracion = duracion;
		this.narrador = narrador;
	}

	public int getDuracion() {
		return duracion;
	}

	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}

	public String getNarrador() {
		return narrador;
	}

	public void setNarrador(String narrador) {
		this.narrador = narrador;
	}

	public String mostrarDatos() {
		return "AudioLibro [duracion=" + duracion + ", narrador=" + narrador + "]";
	}

}
