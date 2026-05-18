package cl.patrones.examen.productos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import cl.patrones.examen.productos.service.ProductoService;
import cl.patrones.examen.descuentos.ProductoConDescuentoDecorator;
import cl.patrones.examen.descuentos.ServicioDescuento;


@Controller
public class AppController {
	
	private final ProductoService productoService;
    private final ServicioDescuento servicioDescuento;

    public AppController(
            ProductoService productoService,
            ServicioDescuento servicioDescuento
    ) {
        this.productoService = productoService;
        this.servicioDescuento = servicioDescuento;
    }

	@GetMapping("/")
    String inicio(Model model, Authentication authentication) {
        boolean esEmpleado = authentication != null
                && authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_EMPLEADO"));

        var productos = productoService.getProductos()
                .stream()
                .map(producto -> new ProductoConDescuentoDecorator(
                        producto,
                        servicioDescuento,
                        LocalDate.now(),
                        esEmpleado
                ))
                .toList();

        model.addAttribute("productos", productos);

        return "inicio";
    }

}
