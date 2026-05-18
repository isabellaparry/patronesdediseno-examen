package cl.patrones.examen.descuentos;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DescuentoConfig {

    @Bean
    ServicioDescuento servicioDescuento() {
        return new ServicioDescuento(List.of(
                new DescuentoCompresorLunes(),
                new DescuentoEsmerilMartes(),
                new DescuentoTaladroMiercoles(),
                new DescuentoEmpleado()
        ));
    }
}