package datos;

public class test {

	public test() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		
		
		Animal[]lista =new Animal[10];
		
		Animal a1 = new Animal("Garfield");
		
		Perro p1 = new Perro("Tony");
		Perro p2 = new Perro("Max");
		
		Gato g1 = new Gato("Pelusa");
		Gato g2 = new Gato("Maximus");
		
		Leon l1 = new Leon("Mufasa");
		Leon l2 = new Leon("Scarf");
		Leon l3 = new Leon("Zimba");
		
		Lobo lb1 = new Lobo("Balto");
		
		lista[0] = p1;
		lista[1] = p2;
		lista[2] = lb1;
		lista[3] = l2;
		lista[4] = l1;
		lista[5] = l3;
		lista[6] = g1;
		lista[7] = g2;
		lista[8] = a1;
		
		System.out.println("Lista de Animales");
		int contador =0;
		int contD =0;
		
			for(Animal obj:lista) {
			if (obj!= null && obj.getAlimentacion()== tipoAlimentacion.CARNIVORA)
				contador++;
			if (obj!= null && obj.getHabitat()== tipoHabitat.DOMESTICO)
				contD++;
			System.out.println(obj);
		}
		System.out.println("La cantidad de carnivoros es: "+contador);
		System.out.println("La cantidad de carnivoros es: "+contD);
	}

}
