package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.time.LocalDate;

import cl.patrones.examen.productos.Producto;

public class DescuentoEmpleado implements ReglaDescuento {

    private static final BigDecimal DESCUENTO = new BigDecimal("0.05");

    @Override
    public boolean aplica(Producto producto, LocalDate fecha, boolean esEmpleado) {
        return esEmpleado;
    }

    @Override
    public BigDecimal obtenerPorcentaje() {
        return DESCUENTO;
    }
}