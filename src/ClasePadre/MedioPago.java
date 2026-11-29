package ClasePadre;

public abstract class MedioPago {
    private static int secuencia = 0; // para generar referencias únicas

    protected String titular;
    protected String moneda;
    protected double saldoDisponible;

    public MedioPago(String titular, String moneda, double saldoDisponible) {
        this.titular = titular;
        this.moneda = moneda;
        this.saldoDisponible = saldoDisponible;
    }

    public String getTitular() { return titular; }
    public String getMoneda() { return moneda; }
    public double getSaldoDisponible() { return saldoDisponible; }

    // Pasos que cada medio de pago define a su manera
    public abstract String getNombreMedio();
    protected abstract double calcularComision(double monto);
    protected abstract String validarReglasPropias(double monto); // null si todo está bien
    protected abstract String getPrefijoReferencia();
    protected abstract String getDetalleProtocolo();

    // Gancho opcional: se ejecuta cuando el cobro fue aprobado
    protected void alAprobar(double monto) { }

    // Flujo general de cobro, común a todos los medios
    public boolean procesarCobro(double monto) {
        if (monto <= 0) {
            return rechazar(monto, "el monto debe ser positivo");
        }
        String motivo = validarReglasPropias(monto);
        if (motivo != null) {
            return rechazar(monto, motivo);
        }
        double comision = calcularComision(monto);
        double total = monto + comision;
        if (total > saldoDisponible) {
            return rechazar(monto, "fondos insuficientes (disponible " + fmt(saldoDisponible) + ")");
        }

        saldoDisponible -= total;
        alAprobar(monto);
        emitirComprobanteAprobado(monto, comision, total);
        return true;
    }

    private void emitirComprobanteAprobado(double monto, double comision, double total) {
        secuencia++;
        String referencia = getPrefijoReferencia() + "-" + String.format("%06d", secuencia);
        System.out.println("------ COMPROBANTE [APROBADO] ------");
        System.out.println("Medio: " + getNombreMedio());
        System.out.println("Titular: " + titular);
        System.out.println("Referencia: " + referencia);
        System.out.println("Detalle: " + getDetalleProtocolo());
        System.out.println("Monto: " + fmt(monto));
        System.out.println("Comisión: " + fmt(comision));
        System.out.println("Total debitado: " + fmt(total));
        System.out.println("Saldo restante: " + fmt(saldoDisponible));
    }

    private boolean rechazar(double monto, String motivo) {
        System.out.println("------ COMPROBANTE [RECHAZADO] ------");
        System.out.println("Medio: " + getNombreMedio());
        System.out.println("Titular: " + titular);
        System.out.println("Monto: " + fmt(monto));
        System.out.println("Motivo: " + motivo);
        return false;
    }

    public void mostrarSaldo() {
        System.out.println(getNombreMedio() + " | " + titular + " | Saldo: " + fmt(saldoDisponible));
    }

    protected String fmt(double valor) {
        return moneda + " " + String.format("%.2f", valor);
    }
}
