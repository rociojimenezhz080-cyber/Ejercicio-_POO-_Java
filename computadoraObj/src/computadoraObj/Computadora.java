package computadoraObj;

public class Computadora {
	String Marca;
	String Color;
	int Modelo;
	double Medida;
	
	void Encender () {
		System.out.println("La computadora de la " + Marca + " se encendio");
	}
	void Actualizar () {
		System.out.println("La computadora de la " + Marca + " se actualizo");
	}
	void Reiniciar () {
		System.out.println("La computadora de la " + Marca + " se reinicio");
	
	}
	void Muestra () {
		System.out.println("Marca: " + Marca);
		System.out.println("Color: " + Color);
		System.out.println("Modelo: " + Modelo);
		System.out.println("Medida: " + Medida);
	}
}
		
