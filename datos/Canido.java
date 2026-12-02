package datos;

public class Canido extends Animal {

	public Canido(String parNombre) {
		super(parNombre);
		
		
	}

	@Override
	public tipoAlimentacion getAlimentacion() {
		
		return tipoAlimentacion.CARNIVORA;
	}

	@Override
	public String getNombreCientifico() {
		// TODO Auto-generated method stub
		return "Canis lupus";
	}

	
}
