import java.util.Locale;
import java.util.Scanner;

public class TestBanco {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("========== SISTEMA DE CUENTAS BANCARIAS ==========");
        System.out.println();

        System.out.println("========== PASO 1: CREAR CUENTAS ==========");

        CuentaAhorro cuentaAna = new CuentaAhorro(
                "AH001",
                "Ana Perez",
                50000,
                "2024-01-15"
        );

        CuentaCorriente cuentaLuis = new CuentaCorriente(
                "CC001",
                "Luis Gomez",
                20000
        );

        CuentaEmpresarial cuentaTech = new CuentaEmpresarial(
                "EM001",
                "Tech Solutions",
                200000,
                "Tech Solutions",
                "123456789-0"
        );

        CuentaAhorro cuentaMaria = new CuentaAhorro(
                "AH002",
                "Maria Lopez",
                15000,
                "2024-02-01"
        );

        System.out.println("Cuentas creadas correctamente con los datos del laboratorio.");
        System.out.println();

        System.out.println("========== PASO 2: INFORMACIÓN INICIAL ==========");

        cuentaAna.mostrarInfo();
        cuentaLuis.mostrarInfo();
        cuentaTech.mostrarInfo();
        cuentaMaria.mostrarInfo();

        System.out.println("========== PASO 3: REALIZAR OPERACIONES ==========");

        System.out.println("--- Ana Perez deposita dinero ---");
        double depositoAna = leerDouble(scanner, "Ingrese el monto que Ana Perez va a depositar: ");
        cuentaAna.depositar(depositoAna);
        System.out.println();

        System.out.println("--- Luis Gomez retira dinero ---");
        double retiroLuis = leerDouble(scanner, "Ingrese el monto que Luis Gomez va a retirar: ");
        cuentaLuis.retirar(retiroLuis);
        System.out.println();

        System.out.println("--- Tech Solutions retira dinero ---");
        double retiroTech = leerDouble(scanner, "Ingrese el monto que Tech Solutions va a retirar: ");
        cuentaTech.retirar(retiroTech);
        System.out.println();

        System.out.println("--- Maria Lopez intenta retirar dinero ---");
        double retiroMaria = leerDouble(scanner, "Ingrese el monto que Maria Lopez va a retirar: ");
        cuentaMaria.retirar(retiroMaria);
        System.out.println();

        System.out.println("========== PASO 4: APLICAR INTERESES ==========");

        cuentaAna.aplicarInteres();
        System.out.println();

        cuentaLuis.aplicarInteres();
        System.out.println();

        cuentaTech.aplicarInteres();
        System.out.println();

        cuentaMaria.aplicarInteres();
        System.out.println();

        System.out.println("========== PASO 5: ESTADO FINAL ==========");

        cuentaAna.mostrarInfo();
        cuentaLuis.mostrarInfo();
        cuentaTech.mostrarInfo();
        cuentaMaria.mostrarInfo();

        System.out.println("========== PASO 6: RESUMEN ==========");

        int totalCuentas = 4;

        double saldoTotal = cuentaAna.getSaldo()
                + cuentaLuis.getSaldo()
                + cuentaTech.getSaldo()
                + cuentaMaria.getSaldo();

        double promedioSaldo = saldoTotal / totalCuentas;

        CuentaBancaria cuentaMayorSaldo = cuentaAna;

        if (cuentaLuis.getSaldo() > cuentaMayorSaldo.getSaldo()) {
            cuentaMayorSaldo = cuentaLuis;
        }

        if (cuentaTech.getSaldo() > cuentaMayorSaldo.getSaldo()) {
            cuentaMayorSaldo = cuentaTech;
        }

        if (cuentaMaria.getSaldo() > cuentaMayorSaldo.getSaldo()) {
            cuentaMayorSaldo = cuentaMaria;
        }

        System.out.println("Total de cuentas: " + totalCuentas);
        System.out.println("Saldo total: " + formatearDinero(saldoTotal));
        System.out.println("Promedio de saldo: " + formatearDinero(promedioSaldo));

        System.out.println("Cuenta con mayor saldo:");
        System.out.println("Número de cuenta: " + cuentaMayorSaldo.getNumeroCuenta());
        System.out.println("Titular: " + cuentaMayorSaldo.getTitular());
        System.out.println("Saldo: " + formatearDinero(cuentaMayorSaldo.getSaldo()));

        scanner.close();
    }

    public static double leerDouble(Scanner scanner, String mensaje) {

        while (true) {
            try {
                System.out.print(mensaje);

                String texto = scanner.nextLine();
                texto = texto.replace(",", ".");

                double valor = Double.parseDouble(texto);

                if (valor <= 0) {
                    System.out.println("Error: el valor debe ser mayor que cero.");
                } else {
                    return valor;
                }

            } catch (NumberFormatException error) {
                System.out.println("Error: debe ingresar un número válido.");
            }
        }
    }

    public static String formatearDinero(double valor) {
        return String.format(Locale.US, "$%,.2f", valor);
    }
}