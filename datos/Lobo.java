package datos;

public class Lobo extends Canido {

	public Lobo(String parNombre) {
		super(parNombre);
		// TODO Auto-generated constructor stub
	}

	@Override
	public tipoSonido getSonido() {
		// TODO Auto-generated method stub
		return tipoSonido.AULLIDO;
	}

	@Override
	public tipoHabitat getHabitat() {
		// TODO Auto-generated method stub
		return tipoHabitat.BOSQUE;
	}
	
	

}
