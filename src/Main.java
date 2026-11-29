import ClaseHija.PagoBilleteraVirtual;
import ClaseHija.PagoCriptomoneda;
import ClaseHija.PagoTarjetaDebito;
import ClasePadre.MedioPago;

public class Main {
    public static void main(String[] args) {
        MedioPago debito = new PagoTarjetaDebito("Laura Gómez", "ARS", 100000,
                "4000123412345678", "1234567890123456789012");
        MedioPago cripto = new PagoCriptomoneda("Carlos Pérez", "USDT", 500,
                "0xABC123DEF4567890ABC123DEF4567890ABC123DE", "Ethereum");
        MedioPago billetera = new PagoBilleteraVirtual("Marta Díaz", "ARS", 40000,
                "marta.diaz.mp", 30000);

        // Colección de operaciones: cada posición es un medio y su monto a cobrar
        MedioPago[] operaciones = { debito, cripto, billetera, cripto, billetera };
        double[] montos = { 25000, 150, 20000, 400, 15000 };

        System.out.println("=== PROCESANDO COBROS ===\n");
        int aprobados = 0;
        int rechazados = 0;
        for (int i = 0; i < operaciones.length; i++) {
            boolean ok = operaciones[i].procesarCobro(montos[i]);
            if (ok) aprobados++; else rechazados++;
            System.out.println();
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Cobros aprobados: " + aprobados);
        System.out.println("Cobros rechazados: " + rechazados);
        System.out.println();

        System.out.println("=== SALDOS FINALES ===");
        MedioPago[] medios = { debito, cripto, billetera };
        for (MedioPago m : medios) {
            m.mostrarSaldo();
        }
    }
}