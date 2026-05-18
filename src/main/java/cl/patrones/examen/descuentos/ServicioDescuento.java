package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import cl.patrones.examen.productos.Producto;

public class ServicioDescuento {

    private final List<ReglaDescuento> reglas;

    public ServicioDescuento(List<ReglaDescuento> reglas) {
        this.reglas = reglas;
    }

    public BigDecimal calcularMayorDescuento(Producto producto, LocalDate fecha, boolean esEmpleado) {
        return reglas.stream()
                .filter(regla -> regla.aplica(producto, fecha, esEmpleado))
                .map(ReglaDescuento::obtenerPorcentaje)
                .max(BigDecimal::compareTo)
                .orElse(BigDecimal.ZERO);
    }
}