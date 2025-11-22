package udla.hernandezvelastegui.poo.clases;

/**
 * Clase Fecha
 * Representa una fecha mediante día, mes y año.
 */
public class Fecha {

    /** Año de la fecha */
    private int year;

    /** Mes de la fecha */
    private int mes;

    /** Día de la fecha */
    private int dia;

    /** Constructor vacío */
    public Fecha() {
    }

    /**
     * Constructor con todos los valores
     * @param year año
     * @param mes mes
     * @param dia día
     */
    public Fecha(int year, int mes, int dia) {
        this.year = year;
        this.mes = mes;
        this.dia = dia;
    }

    /** @return año */
    public int getYear() {
        return this.year;
    }

    /** @param year nuevo año */
    public void setYear(int year) {
        this.year = year;
    }

    /** @return mes */
    public int getMes() {
        return this.mes;
    }

    /** @param mes nuevo mes */
    public void setMes(int mes) {
        this.mes = mes;
    }

    /** @return día */
    public int getDia() {
        return this.dia;
    }

    /** @param dia nuevo día */
    public void setDia(int dia) {
        this.dia = dia;
    }

    /**
     * Formato de la fecha en texto
     * @return fecha en formato dia / mes / año
     */
    @Override
    public String toString() {
        return this.dia + " / " + this.mes + " / " + this.year;
    }
}
