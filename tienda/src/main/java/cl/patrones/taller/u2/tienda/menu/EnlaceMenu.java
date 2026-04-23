package cl.patrones.taller.u2.tienda.menu;

import java.util.ArrayList;
import java.util.List;

import cl.patrones.taller.u2.tienda.menu.util.Slugger;

public class EnlaceMenu implements ItemMenu {

	private final String texto;
	private final String slug;
	private final String enlace;
	private final List<ItemMenu> hijos = new ArrayList<>();

	public EnlaceMenu(String texto, String enlace) {
		this(texto, enlace, List.of());
	}

	public EnlaceMenu(String texto, String enlace, List<? extends ItemMenu> hijos) {
		super();
		// los enlaces fijos tambien usan la misma interfaz del menu
		this.texto = texto;
		this.slug = Slugger.toSlug(texto);
		this.enlace = enlace;
		this.hijos.addAll(hijos);
	}

	@Override
	public String getTexto() {
		return texto;
	}

	@Override
	public String getSlug() {
		return slug;
	}

	@Override
	public String getEnlace() {
		return enlace;
	}

	@Override
	public boolean tieneHijos() {
		return !hijos.isEmpty();
	}

	@Override
	public List<? extends ItemMenu> getHijos() {
		return List.copyOf(hijos);
	}

}
