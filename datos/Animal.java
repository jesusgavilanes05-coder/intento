package datos;

public class Animal {

	String nombreCientifico;
	tipoSonido Sonido;
	tipoAlimentacion Alimentacion;
	tipoHabitat Habitat;
	String nombre;
	
	public Animal(String parNombre) {
		this.nombre =parNombre;
	}

	public String getNombreCientifico() {
		return nombreCientifico;
	}

	public void setNombreCientifico(String nombreCientifico) {
		this.nombreCientifico = nombreCientifico;
	}

	public tipoSonido getSonido() {
		return Sonido;
	}

	public void setSonido(tipoSonido sonido) {
		Sonido = sonido;
	}

	public tipoAlimentacion getAlimentacion() {
		return Alimentacion;
	}

	public void setAlimentacion(tipoAlimentacion alimentacion) {
		Alimentacion = alimentacion;
	}

	public tipoHabitat getHabitat() {
		return Habitat;
	}

	public void setHabitat(tipoHabitat habitat) {
		Habitat = habitat;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "Animal [nombreCientifico=" + getNombreCientifico() + ", Sonido=" + getSonido() + ", Alimentacion=" + getAlimentacion()
				+ ", Habitat=" + getHabitat()+ ", nombre=" + nombre + "]";
	}

	
	
}
