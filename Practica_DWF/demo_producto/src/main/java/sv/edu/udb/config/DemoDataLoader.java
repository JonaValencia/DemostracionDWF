package sv.edu.udb.config;

import sv.edu.udb.model.CategoriaProducto;
import sv.edu.udb.model.Producto;
import sv.edu.udb.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

@Configuration
public class DemoDataLoader
{
    @Bean
    CommandLineRunner initDatabase(ProductoRepository repository) {
        return args -> {
            System.out.println("\n******** INICIANDO DEMOSTRACIÓN JPA ********");
            // Creamos un producto con TODAS las anotaciones en acción
            Producto p = new Producto(
                    "PROD-001",
                    "Laptop Gamer RGB",
                    new BigDecimal("1299.99"),
                    15,
                    CategoriaProducto.ELECTRONICA
            );
            // @Lob
            p.setDescripcionLarga(
                    "Laptop de alto rendimiento con procesador Intel i9, " +
                            "32GB RAM DDR5, SSD 1TB NVMe, tarjeta gráfica RTX 4070, " +
                            "pantalla 15.6\" 165Hz, teclado mecánico RGB. " +
                            "Ideal para gaming y desarrollo de software. " +
                            "Incluye garantía de 2 años y soporte técnico prioritario."
            );
            // @Temporal(DATE)
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.YEAR, 2);
            p.setFechaVencimiento(cal.getTime());
            // @Transient fi este valor NUNCA se guarda en la BD
            p.setEtiquetaTemporal("¡OFERTA ESPECIAL DE LANZAMIENTO!");
            // Guardamos fi Hibernate genera el INSERT
            Producto guardado = repository.save(p);
            System.out.println("Producto guardado: " + guardado);
            System.out.println("ID generado (@GeneratedValue): " + guardado.getId());
            System.out.println("Versión inicial (@Version): " + guardado.getVersion());
            System.out.println("Etiqueta temporal (@Transient): " + guardado.getEtiquetaTemporal());
            System.out.println("(Observa que etiquetaTemporal NO aparece en el INSERT de la consola)");
            // Actualizamos para demostrar @Version
            guardado.setStock(12);
            Producto actualizado = repository.save(guardado);
            System.out.println("Después de UPDATE fi versión ahora es: " + actualizado.getVersion());
            System.out.println("(Hibernate incrementó automáticamente el campo version)");
            System.out.println("========== FIN DEMOSTRACIÓN ==========\n");
            System.out.println("Abre http://localhost:8080/h2-console");
            System.out.println("JDBC URL: jdbc:h2:mem:productodb");
            System.out.println("User: sa   |   Password: (vacío)");
            System.out.println("Luego ejecuta: SELECT * FROM productos;");
        };
    }

}
