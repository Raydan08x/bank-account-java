public class CuentaAhorro extends CuentaBancaria {

    private String fechaApertura;

    private static final double TASA_INTERES = 2.5;
    private static final double SALDO_MINIMO = 10000;

    public CuentaAhorro(String numeroCuenta, String titular, double saldoInicial, String fechaApertura) {

        super(numeroCuenta, titular, saldoInicial, TASA_INTERES);

        if (saldoInicial < SALDO_MINIMO) {
            throw new IllegalArgumentException("Error: la cuenta de ahorro requiere un saldo mínimo de $10,000.");
        }

        this.fechaApertura = fechaApertura;
    }

    public String getFechaApertura() {
        return fechaApertura;
    }

    @Override
    public void retirar(double monto) {

        if (monto <= 0) {
            System.out.println("Error: el monto a retirar debe ser positivo.");
            return;
        }

        if (monto > getSaldo()) {
            System.out.println("Error: saldo insuficiente.");
            System.out.println("Saldo actual: " + formatearDinero(getSaldo()));
            System.out.println("Monto solicitado: " + formatearDinero(monto));
            return;
        }

        actualizarSaldo(getSaldo() - monto);

        System.out.println("Retiro exitoso: " + formatearDinero(monto));
        System.out.println("Nuevo saldo: " + formatearDinero(getSaldo()));
    }

    @Override
    public void mostrarInfo() {
        System.out.println("===== Cuenta de Ahorro =====");
        super.mostrarInfo();
        System.out.println("Fecha de apertura: " + fechaApertura);
        System.out.println();
    }
}