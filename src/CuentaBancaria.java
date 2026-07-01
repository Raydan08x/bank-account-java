import java.util.Locale;

public abstract class CuentaBancaria {

    private String numeroCuenta;
    private String titular;
    private double saldo;
    private double tasaInteres;

    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial, double tasaInteres) {

        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Error: el saldo inicial no puede ser negativo.");
        }

        if (tasaInteres < 0) {
            throw new IllegalArgumentException("Error: la tasa de interés no puede ser negativa.");
        }

        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.tasaInteres = tasaInteres;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    protected void actualizarSaldo(double nuevoSaldo) {
        this.saldo = nuevoSaldo;
    }

    public void depositar(double monto) {

        if (monto <= 0) {
            System.out.println("Error: el monto a depositar debe ser positivo.");
            return;
        }

        saldo += monto;

        System.out.println("Depósito exitoso: " + formatearDinero(monto));
        System.out.println("Nuevo saldo: " + formatearDinero(saldo));
    }

    public abstract void retirar(double monto);

    public void aplicarInteres() {

        double interesGenerado = saldo * tasaInteres / 100;
        saldo += interesGenerado;

        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Interés generado: " + formatearDinero(interesGenerado));
        System.out.println("Nuevo saldo: " + formatearDinero(saldo));
    }

    public void mostrarInfo() {
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + formatearDinero(saldo));
        System.out.println("Tasa de interés: " + tasaInteres + "%");
    }

    protected String formatearDinero(double valor) {
        return String.format(Locale.US, "$%,.2f", valor);
    }
}