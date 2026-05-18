package cl.patrones.examen.descuentos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

import cl.patrones.examen.productos.Producto;

public class ProductoConDescuentoDecorator implements Producto {

    private final Producto producto;
    private final ServicioDescuento servicioDescuento;
    private final LocalDate fecha;
    private final boolean esEmpleado;

    public ProductoConDescuentoDecorator(
            Producto producto,
            ServicioDescuento servicioDescuento,
            LocalDate fecha,
            boolean esEmpleado
    ) {
        this.producto = producto;
        this.servicioDescuento = servicioDescuento;
        this.fecha = fecha;
        this.esEmpleado = esEmpleado;
    }

    @Override
    public String getSku() {
        return producto.getSku();
    }

    @Override
    public String getNombre() {
        return producto.getNombre();
    }

    @Override
    public String getImagen() {
        return producto.getImagen();
    }

    @Override
    public BigDecimal getPrecioLista() {
        return producto.getPrecioLista();
    }

    @Override
    public BigDecimal getPrecioFinal() {
        BigDecimal descuento = getDescuento();

        return producto.getPrecioLista()
                .subtract(producto.getPrecioLista().multiply(descuento))
                .setScale(0, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal getDescuento() {
        return servicioDescuento.calcularMayorDescuento(producto, fecha, esEmpleado);
    }

    public Integer getDescuentoPorcentaje() {
        return getDescuento()
                .multiply(new BigDecimal("100"))
                .intValue();
    }
}