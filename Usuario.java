package udla.hernandezvelastegui.poo.clases;

/**
 * Clase Usuario
 * Representa a un usuario del sistema del supermercado.
 */
public class Usuario {

    /** Nombre del usuario */
    private String nombre;

    /** Código de administrador */
    private int codeAdmin;

    /**
     * Constructor del usuario
     * @param nombre nombre del usuario
     * @param codeAdmin código de administrador
     */
    public Usuario(String nombre, int codeAdmin) {
        this.nombre = nombre;
        this.codeAdmin = codeAdmin;
    }

    /**
     * Constructor que recibe solo el código de administrador
     * @param codeAdmin código de administrador
     */
    public Usuario(int codeAdmin) {
        this.codeAdmin = codeAdmin;
    }

    /** @return nombre del usuario */
    public String getNombre() {
        return this.nombre;
    }

    /** @param nombre nuevo nombre */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** @return código de administrador */
    public int getCodeAdmin() {
        return this.codeAdmin;
    }

    /** @param codeAdmin nuevo código de administrador */
    public void setCodeAdmin(int codeAdmin) {
        this.codeAdmin = codeAdmin;
    }
}
