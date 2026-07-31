package sv.edu.udb.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
/**
 * Entidad Producto - Demuestra todas las anotaciones de mapeo.
 */
@Entity  // 1. @Entity fi marca la clase como entidad JPA
@Table(
        name = "productos",                          // 2. @Table fi nombre real de la tabla
        schema = "PUBLIC",                           // esquema
        uniqueConstraints = {                        // restricción de unicidad
                @UniqueConstraint(name = "uk_codigo_producto",
                        columnNames = {"codigo"})
        }
)

public class Producto
{
    // CLAVE PRIMARIA
    @Id   // 3. @Id fi define la Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 4. @GeneratedValue fi auto-incremento
    @Column(name = "id_producto")    // nombre de la columna PK
    private Long id;

    //COLUMNAS BÁSICAS
    @Column(
            name = "codigo",
            length = 20,       // VARCHAR(20)
            nullable = false,  // NOT NULL
            unique = true      // UNIQUE (además del constraint de @Table)
    )
    private String codigo;
    @Column(
            name = "nombre",
            length = 100,
            nullable = false
    )
    private String nombre;
    @Column(
            name = "precio",
            precision = 10,    // DECIMAL(10,2)
            scale = 2,
            nullable = false
    )
    private BigDecimal precio;
    @Column(
            name = "stock",
            nullable = false,
            columnDefinition = "INTEGER DEFAULT 0"   // valor por defecto a nivel BD
    )

    private Integer stock;

    //  @Lob fi Large Object (CLOB / TEXT)
    @Lob     // 5. @Lob fi se mapea como CLOB/TEXT
    @Column(name = "descripcion_larga")
    private String descripcionLarga;      // textos muy largos

    //  @Enumerated
    @Enumerated(EnumType.STRING)                // 6. @Enumerated fi guarda "ELECTRONICA"
    @Column(name = "categoria", length = 30)    //  en lugar del ordinal (0,1,2...)
    private CategoriaProducto categoria;

    // @Temporal (java.util.Date)
    @Temporal(TemporalType.TIMESTAMP)   // 7. @Temporal fi DATE / TIME / TIMESTAMP
    @Column(name = "fecha_creacion")
    private Date fechaCreacion;
    @Temporal(TemporalType.DATE)
    @Column(name = "fecha_vencimiento")
    private Date fechaVencimiento;        // solo fecha, sin hora

    // @Version fi Optimistic Locking
    @Version                    // 8. @Version fi columna de versión
    @Column(name = "version")   //   Hibernate la incrementa en cada UPDATE
    private Long version;

    // @Transient fi no se persiste
    @Transient                        // 9. @Transient fi no genera columna
    private String etiquetaTemporal;  // solo existe en memoria (cálculos, UI, etc.)

    //  Constructores
    // JPA que pide un constructor vacío
    public Producto() {
    }
    public Producto(String codigo, String nombre, BigDecimal precio,
                    Integer stock, CategoriaProducto categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        this.fechaCreacion = new Date();   // se asigna al crear
    }
    //  Getters y Setters
    // (Si usas Lombok puedes reemplazar todo esto por @Getter @Setter @NoArgsConstructor)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getDescripcionLarga() { return descripcionLarga; }
    public void setDescripcionLarga(String descripcionLarga) {
        this.descripcionLarga = descripcionLarga;
    }
    public CategoriaProducto getCategoria() { return categoria; }
    public void setCategoria(CategoriaProducto categoria) {
        this.categoria = categoria;
    }
    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    public Date getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }

    public String getEtiquetaTemporal() { return etiquetaTemporal; }
    public void setEtiquetaTemporal(String etiquetaTemporal) {
        this.etiquetaTemporal = etiquetaTemporal;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", categoria=" + categoria +
                ", version=" + version +
                ", etiquetaTemporal='" + etiquetaTemporal + '\'' +
                '}';
    }


}
