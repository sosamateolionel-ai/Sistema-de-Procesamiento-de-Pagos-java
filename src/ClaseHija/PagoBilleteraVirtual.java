package ClaseHija;

import ClasePadre.MedioPago;

public class PagoBilleteraVirtual extends MedioPago {
    private static final double COMISION = 0.02; // 2% del monto

    private String alias;
    private double limiteDiario;
    private double acumuladoHoy;

    public PagoBilleteraVirtual(String titular, String moneda, double saldoDisponible,
                                String alias, double limiteDiario) {
        super(titular, moneda, saldoDisponible);
        this.alias = alias;
        this.limiteDiario = limiteDiario;
        this.acumuladoHoy = 0;
    }

    @Override
    public String getNombreMedio() { return "Billetera virtual"; }

    @Override
    protected double calcularComision(double monto) {
        return monto * COMISION;
    }

    @Override
    protected String validarReglasPropias(double monto) {
        if (acumuladoHoy + monto > limiteDiario) {
            return "supera el límite diario (restante " + fmt(limiteDiario - acumuladoHoy) + ")";
        }
        return null;
    }

    // Solo se suma al acumulado del día cuando el cobro se aprobó
    @Override
    protected void alAprobar(double monto) {
        acumuladoHoy += monto;
    }

    @Override
    protected String getPrefijoReferencia() { return "BIL"; }

    @Override
    protected String getDetalleProtocolo() {
        return "Alias " + alias + " | Acumulado del día: " + fmt(acumuladoHoy) +
                " de " + fmt(limiteDiario);
    }
}