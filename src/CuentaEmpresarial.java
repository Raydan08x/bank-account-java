public class CuentaEmpresarial extends CuentaBancaria {

    private String nombreEmpresa;
    private String rut;
    private double comisionRetiro;

    private static final double TASA_INTERES = 1.5;
    private static final double COMISION_RETIRO_DEFECTO = 2000;
    private static final double SALDO_MINIMO = 100000;

    public CuentaEmpresarial(String numeroCuenta, String titular, double saldoInicial,
                             String nombreEmpresa, String rut) {

        super(numeroCuenta, titular, saldoInicial, TASA_INTERES);

        if (saldoInicial < SALDO_MINIMO) {
            throw new IllegalArgumentException("Error: la cuenta empresarial requiere un saldo mínimo de $100,000.");
        }

        this.nombreEmpresa = nombreEmpresa;
        this.rut = rut;
        this.comisionRetiro = COMISION_RETIRO_DEFECTO;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public String getRut() {
        return rut;
    }

    public double getComisionRetiro() {
        return comisionRetiro;
    }

    @Override
    public void retirar(double monto) {

        if (monto <= 0) {
            System.out.println("Error: el monto a retirar debe ser positivo.");
            return;
        }

        double totalRetiro = monto + comisionRetiro;

        if (totalRetiro > getSaldo()) {
            System.out.println("Error: saldo insuficiente.");
            System.out.println("Saldo actual: " + formatearDinero(getSaldo()));
            System.out.println("Monto solicitado: " + formatearDinero(monto));
            System.out.println("Comisión por retiro: " + formatearDinero(comisionRetiro));
            return;
        }

        actualizarSaldo(getSaldo() - monto);
        actualizarSaldo(getSaldo() - comisionRetiro);

        System.out.println("Retiro exitoso: " + formatearDinero(monto));
        System.out.println("Comisión por retiro: " + formatearDinero(comisionRetiro));
        System.out.println("Nuevo saldo: " + formatearDinero(getSaldo()));
    }

    @Override
    public void mostrarInfo() {
        System.out.println("===== Cuenta Empresarial =====");
        super.mostrarInfo();
        System.out.println("Nombre de empresa: " + nombreEmpresa);
        System.out.println("RUT: " + rut);
        System.out.println("Comisión por retiro: " + formatearDinero(comisionRetiro));
        System.out.println();
    }
}