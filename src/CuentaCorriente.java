public class CuentaCorriente extends CuentaBancaria {

    private double limiteSobregiro;
    private double porcentajeComisionSobregiro;

    private static final double TASA_INTERES = 0.0;
    private static final double LIMITE_SOBREGIRO_DEFECTO = 50000;
    private static final double COMISION_SOBREGIRO_DEFECTO = 5.0;

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial,
                           double limiteSobregiro, double porcentajeComisionSobregiro) {

        super(numeroCuenta, titular, saldoInicial, TASA_INTERES);

        if (limiteSobregiro < 0) {
            throw new IllegalArgumentException("Error: el límite de sobregiro no puede ser negativo.");
        }

        if (porcentajeComisionSobregiro < 0) {
            throw new IllegalArgumentException("Error: la comisión por sobregiro no puede ser negativa.");
        }

        this.limiteSobregiro = limiteSobregiro;
        this.porcentajeComisionSobregiro = porcentajeComisionSobregiro;
    }

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial) {
        this(numeroCuenta, titular, saldoInicial, LIMITE_SOBREGIRO_DEFECTO, COMISION_SOBREGIRO_DEFECTO);
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    public double getPorcentajeComisionSobregiro() {
        return porcentajeComisionSobregiro;
    }

    @Override
    public void retirar(double monto) {

        if (monto <= 0) {
            System.out.println("Error: el monto a retirar debe ser positivo.");
            return;
        }

        if (monto > getSaldo() + limiteSobregiro) {
            System.out.println("Error: el monto supera el saldo más el límite de sobregiro.");
            System.out.println("Saldo actual: " + formatearDinero(getSaldo()));
            System.out.println("Límite de sobregiro: " + formatearDinero(limiteSobregiro));
            return;
        }

        actualizarSaldo(getSaldo() - monto);

        System.out.println("Retiro exitoso: " + formatearDinero(monto));

        if (getSaldo() < 0) {
            double montoSobregirado = Math.abs(getSaldo());
            double comision = montoSobregirado * porcentajeComisionSobregiro / 100;

            actualizarSaldo(getSaldo() - comision);

            System.out.println("Comisión por sobregiro: " + formatearDinero(comision));
        }

        System.out.println("Nuevo saldo: " + formatearDinero(getSaldo()));
    }

    @Override
    public void mostrarInfo() {
        System.out.println("===== Cuenta Corriente =====");
        super.mostrarInfo();
        System.out.println("Límite de sobregiro: " + formatearDinero(limiteSobregiro));
        System.out.println("Comisión por sobregiro: " + porcentajeComisionSobregiro + "%");
        System.out.println();
    }
}