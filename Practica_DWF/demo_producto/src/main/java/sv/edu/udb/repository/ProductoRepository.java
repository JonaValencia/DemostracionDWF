package sv.edu.udb.repository;

import sv.edu.udb.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
/**
 * Repositorio Spring Data JPA.
 * Al extender JpaRepository obtenemos automáticamente:
 * save(), findById(), findAll(), delete(), etc.
 */

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>
{
    // List<Producto> findByCategoria(CategoriaProducto categoria);
}
