package udla.hernandezvelastegui.poo.clases;

import java.time.LocalDate;
import java.util.ArrayList;

public class Bodega {

    /** Capacidad máxima de la bodega */
    private int capacidadMaxima;

    /** Lista de productos almacenados */
    private ArrayList<Producto> productos;

    public Bodega(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        this.productos = new ArrayList();
    }


    public int getCapacidadMaxima() {
        return this.capacidadMaxima;
    }


    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }


    public int calcularEspacioOcupado() {
        int total = 0;

        for (Producto p : this.productos) {
            total += p.getCantidadStock();
        }

        return total;
    }


    public int espacioDisponible() {
        return this.capacidadMaxima - this.calcularEspacioOcupado();
    }


    public void agregarProducto(Producto p) {
        int cantidadNueva = p.getCantidadStock();

        if (cantidadNueva <= this.espacioDisponible()) {
            productos.add(p);
            System.out.println("Producto agregado correctamente.");
            System.out.println("Espacio disponible ahora: " + this.espacioDisponible());
        } else {
            System.out.println("No hay espacio suficiente en la bodega.");
            System.out.println("Espacio disponible: " + this.espacioDisponible() +
                    " | Cantidad que intentas agregar: " + cantidadNueva);
        }
    }

    /**
     * Realiza la venta de un producto según su nombre y cantidad solicitada
     * @param nombreProducto nombre del producto
     * @param cantidad cantidad a vender
     * @return valor total de la venta
     */
    public double venderProducto(String nombreProducto, int cantidad) {
        double totalVenta = 0.0;
        boolean encontrado = false;

        for (Producto p : this.productos) {
            if (p.getNombreProducto().equalsIgnoreCase(nombreProducto)) {
                encontrado = true;

                if (p.getCantidadStock() >= cantidad) {
                    p.setCantidadStock(p.getCantidadStock() - cantidad);
                    totalVenta = p.getPrecioVenta() * (double) cantidad;
                    System.out.println("Venta realizada. Stock restante de " + nombreProducto + ": " + p.getCantidadStock());
                } else {
                    System.out.println("Stock insuficiente para " + nombreProducto);
                }
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Producto no encontrado.");
        }

        return totalVenta;
    }

    /**
     * Muestra el inventario actual de la bodega
     * Incluye alertas de productos próximos a vencer o vencidos
     */
    public void mostrarInventario() {
        System.out.println("=== INVENTARIO ACTUAL ===");
        System.out.println("Capacidad máxima: " + this.capacidadMaxima);
        System.out.println("Espacio ocupado: " + this.calcularEspacioOcupado());
        System.out.println("Espacio disponible: " + this.espacioDisponible());
        System.out.println("-------------------------");

        if (this.productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            LocalDate hoy = LocalDate.now();
            int anioHoy = hoy.getYear();
            int mesHoy = hoy.getMonthValue();
            int diaHoy = hoy.getDayOfMonth();

            for (Producto p : this.productos) {
                System.out.println(p);

                if (p instanceof ProductoPerecedero) {
                    ProductoPerecedero perecedero = (ProductoPerecedero) p;

                    // Fecha de vencimiento del producto
                    Fecha fechaVencimiento = perecedero.getFechaVencimiento();
                    int anioV = fechaVencimiento.getYear();
                    int mesV = fechaVencimiento.getMes();
                    int diaV = fechaVencimiento.getDia();

                    if (anioV == anioHoy) {
                        if (mesV == mesHoy) {
                            int diasRestantes = diaV - diaHoy;

                            if (diasRestantes > 0 && diasRestantes <= 15) {
                                System.out.println("ATENCIÓN: El producto \"" + p.getNombreProducto() +
                                        "\" está por vencer en " + diasRestantes + " día(s).");
                            } else if (diasRestantes <= 0) {
                                System.out.println("El producto \"" + p.getNombreProducto() + "\" YA ESTÁ VENCIDO.");
                            }
                        } else if (mesV < mesHoy) {
                            System.out.println("El producto \"" + p.getNombreProducto() + "\" YA ESTÁ VENCIDO.");
                        }

                    } else if (anioV < anioHoy) {
                        System.out.println("El producto \"" + p.getNombreProducto() + "\" YA ESTÁ VENCIDO.");
                    }
                }
            }
        }
    }

    /**
     * Elimina un producto de la bodega según su ID
     * @param idEliminar ID del producto a eliminar
     * @return true si se elimina, false si no se encuentra
     */
    public boolean eliminarProductos(int idEliminar) {
        if (this.productos.isEmpty()) {
            System.out.println("No hay productos para eliminar.");
            return false;
        } else {
            for (int i = 0; i < this.productos.size(); ++i) {
                if (((Producto) this.productos.get(i)).getId() == idEliminar) {
                    this.productos.remove(i);
                    System.out.println("Producto con ID " + idEliminar + " eliminado con éxito.");
                    return true;
                }
            }

            System.out.println("No se encontró ningún producto con ID " + idEliminar + ".");
            return false;
        }
    }
}
