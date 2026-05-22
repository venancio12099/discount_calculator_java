package calculadora_descuentos;
import java.util.Scanner;

public class calculadora_descuentos {  //Creamos la clase calculadora_descuentos
	public static void main(String[] args) {
		
		catalogo_productos[] productos = new catalogo_productos[4]; //Creamos los arrays para catalogo producto, 4 productos.
		productos[0] = new catalogo_productos(501, "Chocolate", 2); // En programacion al listar algo, empezamos por 0 no por 1
		productos[1] = new catalogo_productos(502, "Patatillas", 5);
		productos[2] = new catalogo_productos(503, "Donuts", 4);
		productos[3] = new catalogo_productos(504, "Doritos", 8);
		
		Scanner reader = new Scanner(System.in); // Scanner nos ayuda a conseguir un input

		String otro_producto = "si";
		while (otro_producto.equals("si")) {
		
		System.out.println("Lista de productos: "); //Primer output siempre sera Lista de productos
		
		for (int i = 0; i < productos.length; i++) {  //este bucle imprime los productos y sus precios uno por uno
			catalogo_productos catalogo_productos = productos[i];
			System.out.println(catalogo_productos.getCodigo_producto() + ". " + catalogo_productos.getProducto() + ", " + catalogo_productos.getPrecio() + "$");
		}
		
		System.out.println(" "); //Espacio vacio para crear un salto de linea y que se vea mejor en la terminal 
		System.out.println("Ahora calcula tu descuento."); //Empezamos a calcular, necesitamos pedir los datos al cliente
	
		
		System.out.println("Introduce el codigo del producto: "); 
		int codigo_producto = reader.nextInt();
		
		System.out.println("Introduce la cantidad total del producto a comprar: ");
		int cantidad = reader.nextInt();
		
		System.out.println("Inserta el precio del producto: ");
		int precio_producto = reader.nextInt();
		
		
		int descuento; // Aqui declaramos cuanto valor tendra descuento dependiendo de la cantidad comprada. Usamos un control de flujo.
		if (cantidad >= 50) {
			descuento = 50;
		}
		else if (cantidad >= 30) {
			descuento = 30;
		}
		else if (cantidad >= 10) {
			descuento = 10;
		}
		else {
			descuento = 0;
		}
		
		int total_a_pagar = (precio_producto * cantidad); // Tenemos que definir cuanto es el total a pagar con esta operacion 
		
		int descuento_en_dinero = (total_a_pagar * descuento) / 100;  // aqui estamos calculando el tanto por ciento ya que el descuento estaba en numero entero 
		int precio_final = total_a_pagar - descuento_en_dinero; // este es el precio que saldra a pagar una vez aplicado el descuento 


		System.out.println("");
		System.out.println("Un " + descuento + "% ha sido aplicado en tu compra, el total a pagar es: " + precio_final + "$"); //Por ultimo imprimimos los resultados por pantalla
		
		System.out.println("");
		System.out.println("Deseas comprar algun otro producto? (si/no)");
		otro_producto = reader.next();
	}

	System.out.println("¡Gracias por tu compra!");
		
}
}



