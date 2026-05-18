package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

import cl.patrones.examen.productos.Producto;

public class DescuentoCompresorLunes implements ReglaDescuento {

    private static final BigDecimal DESCUENTO = new BigDecimal("0.06");

    @Override
    public boolean aplica(Producto producto, LocalDate fecha, boolean esEmpleado) {
        return fecha.getDayOfWeek() == DayOfWeek.MONDAY
                && producto.getCategoria().getNombre().equalsIgnoreCase("Compresores de aire");
    }

    @Override
    public BigDecimal obtenerPorcentaje() {
        return DESCUENTO;
    }
}