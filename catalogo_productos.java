package calculadora_descuentos;

public class catalogo_productos {
	
	int codigo_producto;
	String producto;
	int precio;
	
	
	public catalogo_productos(int codigo_producto, String producto, int precio) {
		super();
		this.codigo_producto = codigo_producto;
		this.producto = producto;
		this.precio = precio;
	}

	public int getCodigo_producto() {
		return codigo_producto;
	}
	
	public String getProducto() {
		return producto;
	}


	public int getPrecio() {
		return precio;
	}
		
	
}
