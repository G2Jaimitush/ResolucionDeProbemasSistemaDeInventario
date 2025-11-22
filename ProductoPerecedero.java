package udla.hernandezvelastegui.poo.clases;

/**
 * Clase ProductoPerecedero
 * Representa un producto con fecha de vencimiento.
 */
public class ProductoPerecedero extends Producto {

    /** Fecha de vencimiento del producto */
    private Fecha fechaVencimiento;

    /**
     * Constructor del producto perecedero
     */
    public ProductoPerecedero(String nombreProducto, String proveedor,
                              int cantidadStock, double precioAdquisicion,
                              double precioVenta, Fecha fechaVencimiento,
                              double tiempo_espera) {

        super(nombreProducto, proveedor, cantidadStock, precioAdquisicion, precioVenta, tiempo_espera);
        this.fechaVencimiento = fechaVencimiento;
    }

    /** @return fecha de vencimiento */
    public Fecha getFechaVencimiento() {
        return this.fechaVencimiento;
    }

    /** @param fechaVencimiento nueva fecha de vencimiento */
    public void setFechaVencimiento(Fecha fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    /**
     * Indica si el producto necesita reabastecimiento
     * @return true si el stock es menor a 15
     */

    public boolean requiereReabastecimiento() {
        return this.cantidadStock < 15;
    }

    /**
     * Muestra la información del producto perecedero
     */
    public String toString() {
        return "[Perecedero] ID: " + this.getId() +
                " | Nombre: " + this.getNombreProducto() +
                " | Proveedor: " + this.getProveedor() +
                " | Stock: " + this.cantidadStock +
                " | Precio venta: " + this.getPrecioVenta() +
                " | Vence: " + this.fechaVencimiento.toString() +
                " | Tiempo de entrega: " + this.getTiempo_entrega();
    }
}
