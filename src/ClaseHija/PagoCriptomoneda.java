package ClaseHija;

import ClasePadre.MedioPago;

public class PagoCriptomoneda extends MedioPago {
    private static final double COMISION_RED = 0.005; // 0,5% de fee de red
    private static final double MONTO_MINIMO = 1.0;

    private String direccionWallet;
    private String redBlockchain;

    public PagoCriptomoneda(String titular, String moneda, double saldoDisponible,
                            String direccionWallet, String redBlockchain) {
        super(titular, moneda, saldoDisponible);
        this.direccionWallet = direccionWallet;
        this.redBlockchain = redBlockchain;
    }

    // Cada red exige una cantidad distinta de confirmaciones
    private int getConfirmacionesRequeridas() {
        switch (redBlockchain) {
            case "Bitcoin":  return 3;
            case "Ethereum": return 12;
            default:         return 6;
        }
    }

    private String getWalletAbreviada() {
        return direccionWallet.substring(0, 6) + "..." +
                direccionWallet.substring(direccionWallet.length() - 4);
    }

    @Override
    public String getNombreMedio() { return "Criptomoneda"; }

    @Override
    protected double calcularComision(double monto) {
        return monto * COMISION_RED;
    }

    @Override
    protected String validarReglasPropias(double monto) {
        if (monto < MONTO_MINIMO) {
            return "monto inferior al mínimo de la red (" + fmt(MONTO_MINIMO) + ")";
        }
        return null;
    }

    @Override
    protected String getPrefijoReferencia() { return "TX"; }

    @Override
    protected String getDetalleProtocolo() {
        return "Wallet " + getWalletAbreviada() + " | Red " + redBlockchain +
                " | " + getConfirmacionesRequeridas() + " confirmaciones";
    }
}