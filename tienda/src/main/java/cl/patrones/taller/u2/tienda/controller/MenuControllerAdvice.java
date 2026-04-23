package cl.patrones.taller.u2.tienda.controller;


import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import cl.patrones.taller.u2.catalogo.domain.Categoria;
import cl.patrones.taller.u2.catalogo.service.CategoriaService;
import cl.patrones.taller.u2.tienda.menu.CategoriaMenuAdapter;
import cl.patrones.taller.u2.tienda.menu.EnlaceMenu;
import cl.patrones.taller.u2.tienda.menu.ItemMenu;

@ControllerAdvice
public class MenuControllerAdvice {

	private final CategoriaService categoriaService;

	public MenuControllerAdvice(CategoriaService categoriaService) {
		super();
		this.categoriaService = categoriaService;
	}

	@ModelAttribute("menu")
	public List<ItemMenu> menu() {
		// el menu mezcla enlaces fijos con categorias dinamicas
		var categoriasRaiz = construirMenuCategorias(categoriaService.getCategorias());
		return List.of(
			new EnlaceMenu("Inicio", "/"),
			new EnlaceMenu("Categorias", "/categoria", categoriasRaiz),
			new EnlaceMenu("Ubicacion", "/ubicacion"),
			new EnlaceMenu("Contacto", "/contacto")
		);
	}

	private List<ItemMenu> construirMenuCategorias(List<Categoria> categorias) {
		// primero se adapta cada categoria a item del menu
		Map<Long, CategoriaMenuAdapter> itemsPorId = new LinkedHashMap<>();
		List<ItemMenu> categoriasRaiz = new ArrayList<>();

		for (Categoria categoria : categorias) {
			itemsPorId.put(categoria.getId(), new CategoriaMenuAdapter(categoria));
		}

		// despues se conectan segun la relacion padre e hijo
		for (Categoria categoria : categorias) {
			var itemActual = itemsPorId.get(categoria.getId());
			var padre = categoria.getPadre();

			if (padre == null) {
				categoriasRaiz.add(itemActual);
				continue;
			}

			var itemPadre = itemsPorId.get(padre.getId());
			if (itemPadre != null) {
				itemPadre.agregarHijo(itemActual);
			} else {
				categoriasRaiz.add(itemActual);
			}
		}

		return categoriasRaiz;
	}
	
}
