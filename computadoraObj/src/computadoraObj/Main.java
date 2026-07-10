package computadoraObj;

public class Main {

	public static void main(String[] args) {
		Computadora PC = new Computadora();
		
		PC.Marca = "DELL";
		PC.Color = "Gris";
		PC.Modelo = 2018;
		PC.Medida = 30.45;
				
		PC.Encender();
		PC.Actualizar();
		PC.Reiniciar();
		PC.Muestra();
	}

}
