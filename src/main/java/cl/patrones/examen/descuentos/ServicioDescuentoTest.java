package cl.patrones.examen.descuentos;

import cl.patrones.examen.productos.Producto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ServicioDescuentoTest {

    private Producto producto;
    private ServicioDescuento servicioDescuento;

    @BeforeEach
    void setUp() {
        producto = mock(Producto.class);

        servicioDescuento = new ServicioDescuento(List.of(
                new DescuentoCompresorLunes(),
                new DescuentoEsmerilMartes(),
                new DescuentoTaladroMiercoles(),
                new DescuentoEmpleado()
        ));
    }

    @Test
    void deberiaAplicarSeisPorCientoCuandoEsCompresorYLunes() {
        when(producto.getCategoria()).thenReturn("Compresores de aire");

        BigDecimal descuento = servicioDescuento.calcularMayorDescuento(
                producto,
                LocalDate.of(2026, 1, 5), // lunes
                false
        );

        assertEquals(new BigDecimal("0.06"), descuento);
    }

    @Test
    void deberiaAplicarOchoPorCientoCuandoEsEsmerilYMartes() {
        when(producto.getCategoria()).thenReturn("Esmeriles angulares");

        BigDecimal descuento = servicioDescuento.calcularMayorDescuento(
                producto,
                LocalDate.of(2026, 1, 6), // martes
                false
        );

        assertEquals(new BigDecimal("0.08"), descuento);
    }

    @Test
    void deberiaAplicarDiezPorCientoCuandoEsTaladroYMiercoles() {
        when(producto.getCategoria()).thenReturn("Taladros percutores");

        BigDecimal descuento = servicioDescuento.calcularMayorDescuento(
                producto,
                LocalDate.of(2026, 1, 7), // miércoles
                false
        );

        assertEquals(new BigDecimal("0.10"), descuento);
    }

    @Test
    void deberiaAplicarCincoPorCientoCuandoUsuarioEsEmpleadoYSinDescuentoPorDia() {
        when(producto.getCategoria()).thenReturn("Compresores de aire");

        BigDecimal descuento = servicioDescuento.calcularMayorDescuento(
                producto,
                LocalDate.of(2026, 1, 8), // jueves
                true
        );

        assertEquals(new BigDecimal("0.05"), descuento);
    }

    @Test
    void deberiaAplicarElMayorDescuentoCuandoEmpleadoTambienTienePromocion() {
        when(producto.getCategoria()).thenReturn("Taladros percutores");

        BigDecimal descuento = servicioDescuento.calcularMayorDescuento(
                producto,
                LocalDate.of(2026, 1, 7), // miércoles
                true
        );

        assertEquals(new BigDecimal("0.10"), descuento);
    }

    @Test
    void deberiaRetornarCeroCuandoNoAplicaNingunDescuento() {
        when(producto.getCategoria()).thenReturn("Taladros percutores");

        BigDecimal descuento = servicioDescuento.calcularMayorDescuento(
                producto,
                LocalDate.of(2026, 1, 8), // jueves
                false
        );

        assertEquals(BigDecimal.ZERO, descuento);
    }
}