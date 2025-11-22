package udla.hernandezvelastegui.poo.servicios;

import java.time.LocalDate;
import java.util.Scanner;
import udla.hernandezvelastegui.poo.clases.Bodega;
import udla.hernandezvelastegui.poo.clases.Fecha;
import udla.hernandezvelastegui.poo.clases.Producto;
import udla.hernandezvelastegui.poo.clases.ProductoNoPerecedero;
import udla.hernandezvelastegui.poo.clases.ProductoPerecedero;

public class InventarioService {
    private Bodega bodega;

    public InventarioService(Bodega bodega) {
        this.bodega = bodega;
    }

    public double ingresarProductoPerecedero(Scanner sc) {

        sc.nextLine();
        System.out.println("\n--- Nuevo Producto PERECEDERO ---");

        /** Datos básicos del producto*/
        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.print("Proveedor: ");
        String proveedor = sc.nextLine();

        System.out.print("Cantidad en stock: ");
        int cantidad = sc.nextInt();

        System.out.print("Precio de adquisición (usa coma): ");
        double precioAdq = sc.nextDouble();

        System.out.print("Precio de venta (usa coma): ");
        double precioVenta = sc.nextDouble();

        System.out.print("Tiempo de entrega (hh,mm): ");
        double tiempoEspera = sc.nextDouble();

        /** Fecha actual*/
        LocalDate hoy = LocalDate.now();
        int anioHoy = hoy.getYear();
        int mesHoy = hoy.getMonthValue();
        int diaHoy = hoy.getDayOfMonth();

        /** Año de vencimiento*/
        int anio;
        do {
            System.out.print("Año de vencimiento: ");
            anio = sc.nextInt();
            if (anio < anioHoy) {
                System.out.println("No se puede ingresar un año menor al actual.");
            }
        } while (anio < anioHoy);

        /** Mes de vencimiento*/
        int mes;
        boolean mesValido;
        do {
            System.out.print("Mes de vencimiento: ");
            mes = sc.nextInt();
            mesValido = true;

            if (mes >= 1 && mes <= 12) {
                if (anio == anioHoy && mes < mesHoy) {
                    System.out.println("No se puede ingresar un mes anterior al actual.");
                    mesValido = false;
                }
            } else {
                System.out.println("Mes fuera de rango (1-12).");
                mesValido = false;
            }
        } while (!mesValido);

        /** Día de vencimiento*/
        int dia;
        boolean diaValido;
        do {
            System.out.print("Día de vencimiento: ");
            dia = sc.nextInt();

            diaValido = true;
            int maxDiaMes = LocalDate.of(anio, mes, 1).lengthOfMonth();

            if (dia >= 1 && dia <= maxDiaMes) {
                if (anio == anioHoy && mes == mesHoy && dia <= diaHoy) {
                    System.out.println("La fecha debe ser posterior a la actual.");
                    diaValido = false;
                }
            } else {
                System.out.println("Día fuera de rango para el mes.");
                diaValido = false;
            }

        } while (!diaValido);

        sc.nextLine();

        /** Creación del producto perecedero*/
        Fecha fechaVenc = new Fecha(anio, mes, dia);
        Producto p = new ProductoPerecedero(
                nombre, proveedor, cantidad,
                precioAdq, precioVenta,
                fechaVenc, tiempoEspera
        );

        /**Se agrega a la bodega*/
        this.bodega.agregarProducto(p);

        /** Se retorna el valor del egreso*/
        return precioAdq * (double) cantidad;
    }

    public double ingresarProductoNoPerecedero(Scanner sc) {

        sc.nextLine();
        System.out.println("\n--- Nuevo Producto NO PERECEDERO ---");

        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();

        System.out.print("Proveedor: ");
        String proveedor = sc.nextLine();

        System.out.print("Cantidad en stock: ");
        int cantidad = sc.nextInt();

        System.out.print("Precio de adquisición: ");
        double precioAdq = sc.nextDouble();

        System.out.print("Precio de venta: ");
        double precioVenta = sc.nextDouble();

        System.out.print("Tiempo de entrega: ");
        double tiempoEspera = sc.nextDouble();

        sc.nextLine();
        System.out.print("Categoría (ej: Granos, Limpieza, Bebidas): ");
        String categoria = sc.nextLine();

        /** Creación del producto no perecedero*/
        Producto p = new ProductoNoPerecedero(
                nombre, proveedor, cantidad,
                precioAdq, precioVenta,
                categoria, tiempoEspera
        );

        /** Se agrega a la bodega*/
        this.bodega.agregarProducto(p);

        // Se retorna el valor del egreso
        return precioAdq * (double) cantidad;
    }


    public double procesarVenta(Scanner sc) {

        System.out.println("\n--- Venta de Producto ---");

        System.out.print("Nombre del producto a vender: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad a vender: ");
        int cantidad = sc.nextInt();

        sc.nextLine();

        /** Se realiza la venta en la bodega*/
        return this.bodega.venderProducto(nombre, cantidad);
    }
}
