package udla.hernandezvelastegui.poo.supermercado;

import java.time.LocalDate;
import java.util.Scanner;
import udla.hernandezvelastegui.poo.clases.Bodega;
import udla.hernandezvelastegui.poo.clases.Cuenta;
import udla.hernandezvelastegui.poo.clases.Usuario;
import udla.hernandezvelastegui.poo.servicios.InventarioService;

public class Supermercado {
    public static void main(String[] args) {

        /** Objeto Scanner para lectura de datos desde la consola. */
        Scanner sc = new Scanner(System.in);
        System.out.println("=== SISTEMA DE INVENTARIO SUPERMERCADO ===");

        /** Obtiene la fecha actual del sistema y la muestra al usuario. */
        LocalDate fechaActual = LocalDate.now();
        System.out.println("Fecha actual: " + String.valueOf(fechaActual));

        /**Sección de configuración de la capacidad de la bodega.*/
        int capacidad;
        do {
            System.out.print("Ingrese la capacidad máxima de la Bodega (en unidades): ");
            capacidad = sc.nextInt();
            sc.nextLine(); /** Limpieza del buffer del Scanner. */
            if (capacidad <= 0) {
                System.out.println("La capacidad debe ser mayor que cero.");
            }
        } while (capacidad <= 0);

        /**Sección de configuración del saldo inicial de la empresa.
         * Se valida que el saldo inicial sea mayor que cero (no negativo ni cero).
         */
        int saldo_i;
        do {
            System.out.print("Ingrese el saldo inicial de la empresa (en dólares): $");
            saldo_i = sc.nextInt();
            sc.nextLine(); /** Limpieza del buffer del Scanner. */
            if (saldo_i <= 0) {
                System.out.println("El saldo no puede ser negativo.");
            }
        } while (saldo_i <= 0);

        /**Creación del usuario del sistema. Se asigna un código de
         administrador fijo (por ejemplo, 175482), y se pide al usuario que
         ingrese su nombre.*/
        Usuario user = new Usuario(175482);
        System.out.print("Ingrese el nombre de usuario: ");
        String nombreIngresado = sc.nextLine();
        user.setNombre(nombreIngresado);


        Bodega bodega = new Bodega(capacidad);
        InventarioService inventario = new InventarioService(bodega);
        Cuenta cuenta = new Cuenta(saldo_i);

        System.out.println("BIENVENIDO " + user.getNombre());

        /**
         Menú principal del sistema.
         El menú se ejecuta en un bucle do-while hasta que el usuario
         seleccione la opción 7 (Salir).
         */
        int opcion;
        do {
            System.out.println("\n----- MENÚ -----");
            System.out.println("1. Agregar producto PERECEDERO (ADMIN)");
            System.out.println("2. Agregar producto NO PERECEDERO (ADMIN)");
            System.out.println("3. Vender producto");
            System.out.println("4. Mostrar inventario");
            System.out.println("5. Mostrar Cuenta (ADMIN)");
            System.out.println("6. Eliminar Productos");
            System.out.println("7. Salir");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); /** Limpieza del buffer del Scanner. */

            switch (opcion) {
                case 1:
                    /**
                     Solo está disponible para el administrador, por lo que
                     se solicita el código de administrador antes de continuar.
                     */
                    System.out.print("Ingresa codigo admin: ");
                    int codeAdmin = sc.nextInt();

                    /** Verificación del código de administrador. */
                    if (codeAdmin == user.getCodeAdmin()) {
                        double egreso1 = inventario.ingresarProductoPerecedero(sc);
                        cuenta.registroEgreso(egreso1);
                        break;
                    } else {
                        System.out.println("NO ERES ADMIN");
                        break;
                    }

                case 2:
                    System.out.print("Ingresa codigo admin: ");
                    int codeAdmin2 = sc.nextInt();

                    /** Verificación del código de administrador. */
                    if (codeAdmin2 == user.getCodeAdmin()) {
                        double egreso = inventario.ingresarProductoNoPerecedero(sc);

                        /** Registra el egreso en la cuenta de la empresa. */
                        cuenta.registroEgreso(egreso);
                        break;
                    } else {
                        System.out.println("NO ERES ADMIN");
                        break;
                    }

                case 3:
                    double ingreso = inventario.procesarVenta(sc);
                    cuenta.registroIngreso(ingreso);
                    break;

                case 4:
                    bodega.mostrarInventario();
                    break;

                case 5:
                    System.out.print("Ingrese codigo admin: ");
                    int codeAdim2 = sc.nextInt();

                    /** Verificación del código de administrador. */
                    if (codeAdim2 == user.getCodeAdmin()) {
                        cuenta.consultaCuenta();
                        break;
                    } else {
                        System.out.println("No eres admin");
                    }

                case 6:
                    System.out.print("Ingrese el ID del producto a eliminar: ");
                    int idEliminar = sc.nextInt();
                    sc.nextLine(); /** Limpieza del buffer del Scanner. */

                    bodega.eliminarProductos(idEliminar);
                    break;

                case 7:
                    /**
                     * Opción 7:
                     * Cerrar el sistema,se muestra un mensaje de despedida personalizado con el nombre del usuario.
                     */
                    System.out.println("Gracias por usar el sistema. Adiós " + user.getNombre());
                    break;

                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 7); /** El menú se repite hasta que la opción sea 7 (Salir). */

    }
}