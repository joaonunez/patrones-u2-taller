package cl.patrones.taller.u2.tienda.menu;

import java.util.ArrayList;
import java.util.List;

import cl.patrones.taller.u2.catalogo.domain.Categoria;
import cl.patrones.taller.u2.tienda.menu.util.Slugger;

public class CategoriaMenuAdapter implements ItemMenu {

	private final Categoria categoria;
	private final List<ItemMenu> hijos = new ArrayList<>();

	public CategoriaMenuAdapter(Categoria categoria) {
		super();
		this.categoria = categoria;
	}

	public void agregarHijo(ItemMenu hijo) {
		// asi se arma la jerarquia del menu en memoria
		hijos.add(hijo);
	}

	@Override
	public String getTexto() {
		return categoria.getNombre();
	}

	@Override
	public String getSlug() {
		return Slugger.toSlug(categoria.getNombre());
	}

	@Override
	public String getEnlace() {
		// la vista espera este formato de enlace para cada categoria
		return String.format("/categoria/%d/%s", categoria.getId(), getSlug());
	}

	@Override
	public boolean tieneHijos() {
		return !hijos.isEmpty();
	}

	@Override
	public List<? extends ItemMenu> getHijos() {
		return List.copyOf(hijos);
	}

	public Categoria getCategoria() {
		return categoria;
	}

}
