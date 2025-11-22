package udla.hernandezvelastegui.poo.clases;

/**
 * Clase ProductoNoPerecedero
 * Representa un producto que no tiene fecha de vencimiento.
 */
public class ProductoNoPerecedero extends Producto {

    /** Categoría del producto (ej: Granos, Limpieza, Bebidas) */
    private String categoria;

    /**
     * Constructor del producto no perecedero
     */
    public ProductoNoPerecedero(String nombreProducto, String proveedor,
                                int cantidadStock, double precioAdquisicion,
                                double precioVenta, String categoria,
                                double tiempo_espera) {

        super(nombreProducto, proveedor, cantidadStock, precioAdquisicion, precioVenta, tiempo_espera);
        this.categoria = categoria;
    }

    /** @return categoría del producto */
    public String getCategoria() {
        return this.categoria;
    }

    /** @param categoria nueva categoría */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     * Indica si el producto necesita reabastecimiento
     * @return true si el stock es menor a 10
     */

    public boolean requiereReabastecimiento() {
        return this.cantidadStock < 10;
    }

    /**
     * Muestra la información del producto no perecedero
     */

    public String toString() {
        return "[No perecedero] ID: " + this.getId() +
                " | Nombre: " + this.getNombreProducto() +
                " | Proveedor: " + this.getProveedor() +
                " | Stock: " + this.cantidadStock +
                " | Precio venta: " + this.getPrecioVenta() +
                " | Categoría: " + this.categoria +
                " | Tiempo de entrega: " + this.getTiempo_entrega();
    }
}
