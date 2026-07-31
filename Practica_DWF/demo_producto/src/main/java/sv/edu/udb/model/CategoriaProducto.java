package sv.edu.udb.model;

/**
 * Enumeración que representa las categorías posibles de un producto.
 * Se usará con @Enumerated(EnumType.STRING) para guardar el nombre
 * legible en la base de datos en lugar del índice ordinal.
 */
public enum CategoriaProducto
{
    ELECTRONICA,
    ROPA,
    ALIMENTOS,
    HOGAR,
    DEPORTES,
    OTROS
}
