package tp6_ej4_f_d;

public class Cuenta {
    private String nombre;
    private String numeroCuenta;
    private double tipoInteres;
    private double saldo;

    public Cuenta() {
        nombre = "";
        numeroCuenta = "";
        tipoInteres = 0.0;
        saldo = 0.0;
    }

    public Cuenta(String nombre, String numeroCuenta, double tipoInteres, double saldo) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.tipoInteres = tipoInteres;
        this.saldo = saldo;
    }
    
    public Cuenta(Cuenta c) {
        this.nombre = c.nombre;
        this.numeroCuenta = c.numeroCuenta;
        this.tipoInteres = c.tipoInteres;
        this.saldo = c.saldo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getTipoInteres() {
        return tipoInteres;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public boolean ingreso(double cantidad) {
        if (cantidad < 0) {
            return false;
        }
        saldo += cantidad;
        return true;
    }

    public boolean reintegro(double cantidad) {
        if (cantidad < 0 || cantidad > saldo) {
            return false;
        }
        saldo -= cantidad;
        return true;
    }

    public boolean Transferencia(Cuenta destino, double importe) {

        if (importe < 0 || importe > saldo) {
            return false;
        }

        saldo -= importe;
        destino.saldo += importe;

        return true;
    }
}
