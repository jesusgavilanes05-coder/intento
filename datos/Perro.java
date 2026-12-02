package datos;

public class Perro extends Canido {

	public Perro(String parNombre) {
		super(parNombre);
	
	}

	@Override
	public String getNombreCientifico() {
		// TODO Auto-generated method stub
		return super.getNombreCientifico()+" familiaris";
	}

	@Override
	public tipoSonido getSonido() {
		// TODO Auto-generated method stub
		return tipoSonido.LADRIDO;
	}

	@Override
	public tipoHabitat getHabitat() {
		// TODO Auto-generated method stub
		return tipoHabitat.DOMESTICO;
	}
	
	

}
