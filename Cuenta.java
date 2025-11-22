package udla.hernandezvelastegui.poo.clases;

/**
 * Clase Cuenta
 * Representa la cuenta del supermercado y gestiona su saldo.
 */
public class Cuenta {

    /** Saldo actual de la cuenta */
    private double saldo;

    /** Último ingreso registrado */
    private double ultimoIng;

    /** Último egreso registrado */
    private double ultimoEgr;

    /**
     * Constructor de la cuenta
     * @param saldoI saldo inicial
     */
    public Cuenta(int saldoI) {
        this.saldo = (double) saldoI;
    }

    /** @return saldo actual */
    public double getSaldo() {
        return this.saldo;
    }

    /** @param saldo nuevo saldo */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /** @return último ingreso */
    public double getUltimoIng() {
        return this.ultimoIng;
    }

    /** @param ultimoIng valor del último ingreso */
    public void setUltimoIng(double ultimoIng) {
        this.ultimoIng = ultimoIng;
    }

    /** @return último egreso */
    public double getUltimoEgr() {
        return this.ultimoEgr;
    }

    /** @param ultimoEgr valor del último egreso */
    public void setUltimoEgr(double ultimoEgr) {
        this.ultimoEgr = ultimoEgr;
    }

    /**
     * Registra un ingreso en la cuenta
     * @param ingreso valor a sumar al saldo
     */
    public void registroIngreso(double ingreso) {
        this.saldo += ingreso;
        this.ultimoIng = ingreso;
    }

    /**
     * Registra un egreso en la cuenta si hay saldo suficiente
     * @param egreso valor a restar del saldo
     */
    public void registroEgreso(double egreso) {
        if (egreso <= this.saldo) {
            this.saldo -= egreso;
            this.ultimoEgr = egreso;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    /**
     * Muestra la información básica de la cuenta
     */
    public void consultaCuenta() {
        System.out.println("Saldo: " + this.saldo);
        System.out.println("Último Egreso: " + this.ultimoEgr);
        System.out.println("Último Ingreso: " + this.ultimoIng);
    }
}
