package datos;

public class Leon extends Felino {

	public Leon(String parNombre) {
		super(parNombre);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getNombreCientifico() {
		// TODO Auto-generated method stub
		return "Panthera leo";
	}

	@Override
	public tipoSonido getSonido() {
		// TODO Auto-generated method stub
		return tipoSonido.RUGIDO;
	}

	@Override
	public tipoAlimentacion getAlimentacion() {
		// TODO Auto-generated method stub
		return tipoAlimentacion.CARNIVORA;
	}

	@Override
	public tipoHabitat getHabitat() {
		// TODO Auto-generated method stub
		return tipoHabitat.PRADERA;
	}
	
	

}
