package cl.patrones.taller.u2.tienda.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.patrones.taller.u2.bodegaje.domain.Producto;
import cl.patrones.taller.u2.bodegaje.service.BodegajeService;
import cl.patrones.taller.u2.catalogo.domain.Aviso;
import cl.patrones.taller.u2.catalogo.domain.Categoria;
import cl.patrones.taller.u2.catalogo.service.CategoriaService;
import cl.patrones.taller.u2.catalogo.service.ClasificacionService;
import cl.patrones.taller.u2.tienda.adapter.ProductoAvisoAdapter;

@Service
public class AvisoService {

	private BodegajeService bodegajeService;
	private ClasificacionService clasificacionService;
	private CategoriaService categoriaService;

	public AvisoService(
			BodegajeService bodegajeService,
			ClasificacionService clasificacionService,
			CategoriaService categoriaService
	) {
		super();
		this.bodegajeService = bodegajeService;
		this.clasificacionService = clasificacionService;
		this.categoriaService = categoriaService;
	}

	public List<Aviso> getAvisos() {
		return bodegajeService.getProductos().stream()
				.map(this::crearAviso)
				.flatMap(Optional::stream)
				.toList();
	}

	public List<Aviso> getAvisosPorCategoria(Long categoriaId) {
		var categoriaBuscada = categoriaService.getCategoriaPorId(categoriaId);
		if(categoriaBuscada.isEmpty()) {
			return List.of();
		}
		
		// incluye avisos clasificados en la categoria pedida y en sus hijas
		return getAvisos().stream()
				.filter(aviso -> perteneceACategoria(aviso.getCategoria(), categoriaBuscada.get()))
				.toList();
	}

	// solo publica productos que tienen clasificacion valida
	private Optional<Aviso> crearAviso(Producto producto) {
		return clasificacionService.getClasificacionPorSku(producto.getSku())
				.map(clasificacion -> clasificacion.getCategoria())
				.flatMap(this::resolverCategoria)
				.map(categoria -> new ProductoAvisoAdapter(producto, categoria).toAviso());
	}

	private Optional<Categoria> resolverCategoria(Categoria categoria) {
		if(categoria == null || categoria.getId() == null) {
			return Optional.empty();
		}
		return categoriaService.getCategoriaPorId(categoria.getId()).or(() -> Optional.of(categoria));
	}

	private boolean perteneceACategoria(Categoria categoriaActual, Categoria categoriaBuscada) {
		while(categoriaActual != null) {
			if(categoriaActual.getId().equals(categoriaBuscada.getId())) {
				return true;
			}
			categoriaActual = categoriaActual.getPadre();
		}
		return false;
	}
	
}
