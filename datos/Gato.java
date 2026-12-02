package datos;

public class Gato extends Felino {

	public Gato(String parNombre) {
		super(parNombre);
		// TODO Auto-generated constructor stub
	}

	@Override
	public String getNombreCientifico() {
		// TODO Auto-generated method stub
		return "Felis silvestris catus";
	}

	@Override
	public tipoSonido getSonido() {
		// TODO Auto-generated method stub
		return tipoSonido.MAULLIDO;
	}

	@Override
	public tipoAlimentacion getAlimentacion() {
		// TODO Auto-generated method stub
		return tipoAlimentacion.RATONES;
	}

	@Override
	public tipoHabitat getHabitat() {
		// TODO Auto-generated method stub
		return tipoHabitat.DOMESTICO;
	}
	

}
