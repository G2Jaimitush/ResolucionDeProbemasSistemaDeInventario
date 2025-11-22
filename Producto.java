package udla.hernandezvelastegui.poo.clases;

/**
 * Clase Producto
 * Representa un producto genérico dentro del inventario.
 */
public class Producto {

    /** Nombre del producto */
    private String nombreProducto;

    /** Proveedor del producto */
    private String proveedor;

    /** Cantidad disponible en stock */
    protected int cantidadStock;

    /** Precio de adquisición del producto */
    private double precioAdquisicion;

    /** Precio de venta del producto */
    private double precioVenta;

    /** ID único del producto */
    private int id;

    /** Contador para generar IDs automáticos */
    private static int contadorId = 1;

    /** Tiempo de entrega del producto */
    private double tiempo_entrega;

    /**
     * Constructor del producto
     */
    public Producto(String nombreProducto, String proveedor, int cantidadStock,
                    double precioAdquisicion, double precioVenta, double tiempo_entrega) {

        this.id = contadorId++;
        this.nombreProducto = nombreProducto;
        this.proveedor = proveedor;
        this.cantidadStock = cantidadStock;
        this.precioAdquisicion = precioAdquisicion;
        this.precioVenta = precioVenta;
        this.tiempo_entrega = tiempo_entrega;
    }

    /** @return ID del producto */
    public int getId() {
        return this.id;
    }

    /** @return nombre del producto */
    public String getNombreProducto() {
        return this.nombreProducto;
    }

    /** @param nombreProducto nuevo nombre */
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    /** @return proveedor del producto */
    public String getProveedor() {
        return this.proveedor;
    }

    /** @param proveedor nuevo proveedor */
    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    /** @return cantidad en stock */
    public int getCantidadStock() {
        return this.cantidadStock;
    }

    /** @param cantidadStock nueva cantidad */
    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    /** @return precio de adquisición */
    public double getPrecioAdquisicion() {
        return this.precioAdquisicion;
    }

    /** @param precioAdquisicion nuevo precio de adquisición */
    public void setPrecioAdquisicion(double precioAdquisicion) {
        this.precioAdquisicion = precioAdquisicion;
    }

    /** @return precio de venta */
    public double getPrecioVenta() {
        return this.precioVenta;
    }

    /** @return tiempo de entrega */
    public double getTiempo_entrega() {
        return this.tiempo_entrega;
    }

    /** @param tiempo_entrega nuevo tiempo de entrega */
    public void setTiempo_entrega(double tiempo_entrega) {
        this.tiempo_entrega = tiempo_entrega;
    }

    /** @param precioVenta nuevo precio de venta */
    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    /**
     * Indica si el producto necesita reabastecimiento
     * @return true si el stock es menor a 10
     */
    public boolean requiereReabastecimiento() {
        return this.cantidadStock < 10;
    }

    /**
     * Muestra la información básica del producto
     */

    public String toString() {
        return "[Producto genérico] ID: " + this.id +
                " | Nombre: " + this.nombreProducto +
                " | Proveedor: " + this.proveedor +
                " | Stock: " + this.cantidadStock +
                " | Precio venta: " + this.precioVenta;
    }
}
