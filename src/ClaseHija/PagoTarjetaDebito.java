package ClaseHija;

import ClasePadre.MedioPago;

public class PagoTarjetaDebito extends MedioPago {
    private static final double COMISION = 0.01; // 1% del monto

    private String numeroTarjeta;
    private String claveInterbancaria;

    public PagoTarjetaDebito(String titular, String moneda, double saldoDisponible,
                             String numeroTarjeta, String claveInterbancaria) {
        super(titular, moneda, saldoDisponible);
        this.numeroTarjeta = numeroTarjeta;
        this.claveInterbancaria = claveInterbancaria;
    }

    private String getNumeroEnmascarado() {
        return "**** **** **** " + numeroTarjeta.substring(numeroTarjeta.length() - 4);
    }

    @Override
    public String getNombreMedio() { return "Tarjeta de débito"; }

    @Override
    protected double calcularComision(double monto) {
        return monto * COMISION;
    }

    @Override
    protected String validarReglasPropias(double monto) {
        if (numeroTarjeta.length() != 16) {
            return "número de tarjeta inválido";
        }
        if (claveInterbancaria.length() != 22) {
            return "clave interbancaria inválida";
        }
        return null;
    }

    @Override
    protected String getPrefijoReferencia() { return "DEB"; }

    @Override
    protected String getDetalleProtocolo() {
        return "Tarjeta " + getNumeroEnmascarado() + " | Autorizado por el banco emisor";
    }
}