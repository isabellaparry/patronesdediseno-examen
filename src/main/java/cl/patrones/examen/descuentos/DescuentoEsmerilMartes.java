package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;

import cl.patrones.examen.productos.Producto;

public class DescuentoEsmerilMartes implements ReglaDescuento {

    private static final BigDecimal DESCUENTO = new BigDecimal("0.08");

    @Override
    public boolean aplica(Producto producto, LocalDate fecha, boolean esEmpleado) {
        return fecha.getDayOfWeek() == DayOfWeek.TUESDAY
                && producto.getCategoria().getNombre().equalsIgnoreCase("Esmeriles angulares");
    }

    @Override
    public BigDecimal obtenerPorcentaje() {
        return DESCUENTO;
    }
}