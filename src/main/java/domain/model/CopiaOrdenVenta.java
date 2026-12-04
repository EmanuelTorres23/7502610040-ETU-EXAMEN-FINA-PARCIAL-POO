package domain.model;

import java.time.LocalDate;

public class CopiaOrdenVenta {
    private String codigoOrden;
    private String tipoCopia;
    private LocalDate fechaGeneracion;
    private boolean utilizadaComoFactura;

    public CopiaOrdenVenta() {
    }

    public CopiaOrdenVenta(String codigoOrden, String tipoCopia,
                           LocalDate fechaGeneracion, boolean utilizadaComoFactura) {
        this.codigoOrden = codigoOrden;
        this.tipoCopia = tipoCopia;
        this.fechaGeneracion = fechaGeneracion;
        this.utilizadaComoFactura = utilizadaComoFactura;
    }

    public String obtenerCopia() {
        return "Copia [" + tipoCopia + "] Orden: " + codigoOrden
                + " | Fecha: " + fechaGeneracion + " | Factura: " + utilizadaComoFactura;
    }

    public void archivar() {
        this.utilizadaComoFactura = true;
    }

    public String getCodigoOrden() { return codigoOrden; }
    public void setCodigoOrden(String codigoOrden) { this.codigoOrden = codigoOrden; }
    public String getTipoCopia() { return tipoCopia; }
    public void setTipoCopia(String tipoCopia) { this.tipoCopia = tipoCopia; }
    public LocalDate getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(LocalDate fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }
    public boolean isUtilizadaComoFactura() { return utilizadaComoFactura; }
    public void setUtilizadaComoFactura(boolean utilizadaComoFactura) { this.utilizadaComoFactura = utilizadaComoFactura; }
}