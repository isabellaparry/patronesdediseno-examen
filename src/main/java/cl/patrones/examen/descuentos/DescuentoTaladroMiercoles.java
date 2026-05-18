package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

import cl.patrones.examen.productos.Producto;

public class DescuentoTaladroMiercoles implements ReglaDescuento {

    private static final BigDecimal DESCUENTO = new BigDecimal("0.10");

    @Override
    public boolean aplica(Producto producto, LocalDate fecha, boolean esEmpleado) {
        return fecha.getDayOfWeek() == DayOfWeek.WEDNESDAY
                && producto.getCategoria().getNombre().equalsIgnoreCase("Taladros percutores");
    }

    @Override
    public BigDecimal obtenerPorcentaje() {
        return DESCUENTO;
    }
}