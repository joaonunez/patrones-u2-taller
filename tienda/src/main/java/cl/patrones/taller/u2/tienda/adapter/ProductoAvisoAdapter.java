package cl.patrones.taller.u2.tienda.adapter;

import cl.patrones.taller.u2.bodegaje.domain.Producto;
import cl.patrones.taller.u2.bodegaje.domain.Stock;
import cl.patrones.taller.u2.catalogo.domain.Aviso;
import cl.patrones.taller.u2.catalogo.domain.Categoria;

public class ProductoAvisoAdapter {

	private Producto producto;
	private Categoria categoria;

	public ProductoAvisoAdapter(Producto producto, Categoria categoria) {
		super();
		this.producto = producto;
		this.categoria = categoria;
	}

	public Aviso toAviso() {
		return new Aviso(
			producto.getId(),
			producto.getSku(),
			producto.getNombre(),
			calcularPrecio(),
			producto.getImagen(),
			calcularStock(),
			categoria
		);
	}

	// aplica el recargo pedido por la actividad
	public Long calcularPrecio() {
		return producto.getCosto() * 130 / 100;
	}

	// suma el stock disponible en todas las bodegas
	public int calcularStock() {
		return producto.getStocks().stream().mapToInt(Stock::getCantidad).sum();
	}
	
}
