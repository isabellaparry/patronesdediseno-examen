package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.LocalDate;

import cl.patrones.examen.productos.Producto;

public interface ReglaDescuento {

    boolean aplica(Producto producto, LocalDate fecha, boolean esEmpleado);

    BigDecimal obtenerPorcentaje();
}