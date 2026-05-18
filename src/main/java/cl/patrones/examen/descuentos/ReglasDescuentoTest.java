package cl.patrones.examen.descuentos;

import cl.patrones.examen.productos.Producto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ReglasDescuentoTest {

    @Test
    void descuentoCompresorLunesDeberiaAplicarSoloALunesYCompresores() {
        Producto producto = mock(Producto.class);
        when(producto.getCategoria()).thenReturn("Compresores de aire");

        DescuentoCompresorLunes regla = new DescuentoCompresorLunes();

        assertTrue(regla.aplica(producto, LocalDate.of(2026, 1, 5), false));
        assertEquals(new BigDecimal("0.06"), regla.obtenerPorcentaje());
    }

    @Test
    void descuentoCompresorLunesNoDeberiaAplicarElMartes() {
        Producto producto = mock(Producto.class);
        when(producto.getCategoria()).thenReturn("Compresores de aire");

        DescuentoCompresorLunes regla = new DescuentoCompresorLunes();

        assertFalse(regla.aplica(producto, LocalDate.of(2026, 1, 6), false));
    }

    @Test
    void descuentoEsmerilMartesDeberiaAplicarSoloAMartesYEsmeriles() {
        Producto producto = mock(Producto.class);
        when(producto.getCategoria()).thenReturn("Esmeriles angulares");

        DescuentoEsmerilMartes regla = new DescuentoEsmerilMartes();

        assertTrue(regla.aplica(producto, LocalDate.of(2026, 1, 6), false));
        assertEquals(new BigDecimal("0.08"), regla.obtenerPorcentaje());
    }

    @Test
    void descuentoTaladroMiercolesDeberiaAplicarSoloAMiercolesYTaladros() {
        Producto producto = mock(Producto.class);
        when(producto.getCategoria()).thenReturn("Taladros percutores");

        DescuentoTaladroMiercoles regla = new DescuentoTaladroMiercoles();

        assertTrue(regla.aplica(producto, LocalDate.of(2026, 1, 7), false));
        assertEquals(new BigDecimal("0.10"), regla.obtenerPorcentaje());
    }

    @Test
    void descuentoEmpleadoDeberiaAplicarCuandoUsuarioEsEmpleado() {
        Producto producto = mock(Producto.class);

        DescuentoEmpleado regla = new DescuentoEmpleado();

        assertTrue(regla.aplica(producto, LocalDate.of(2026, 1, 8), true));
        assertEquals(new BigDecimal("0.05"), regla.obtenerPorcentaje());
    }

    @Test
    void descuentoEmpleadoNoDeberiaAplicarCuandoUsuarioNoEsEmpleado() {
        Producto producto = mock(Producto.class);

        DescuentoEmpleado regla = new DescuentoEmpleado();

        assertFalse(regla.aplica(producto, LocalDate.of(2026, 1, 8), false));
    }
}