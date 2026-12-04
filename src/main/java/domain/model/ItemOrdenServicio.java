package domain.model;

import java.time.LocalDateTime;

public class ItemOrdenServicio {
    private int consecutivo;
    private String codigoServicio;
    private String nombre;
    private int cantidad;
    private double precioVenta;
    private double porcentajeIva;
    private double valorIva;
    private double precioConIva;
    private double descuento;
    private double precioTotal;
    private String descripcionAplicada;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private int duracionEstimada;

    public ItemOrdenServicio() {
    }

    public ItemOrdenServicio(int consecutivo, String codigoServicio, String nombre, int cantidad,
                             double precioVenta, double porcentajeIva, double descuento,
                             String descripcionAplicada, int duracionEstimada) {
        this.consecutivo = consecutivo;
        this.codigoServicio = codigoServicio;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precioVenta = precioVenta;
        this.porcentajeIva = porcentajeIva;
        this.descuento = descuento;
        this.descripcionAplicada = descripcionAplicada;
        this.duracionEstimada = duracionEstimada;
        this.valorIva = calcularValorIva();
        this.precioConIva = precioVenta + (precioVenta * (porcentajeIva / 100.0));
        this.precioTotal = calcularPrecioTotal();
    }

    public double calcularValorIva() {
        double subtotal = Math.max(0.0, (precioVenta * cantidad) - descuento);
        this.valorIva = subtotal * (porcentajeIva / 100.0);
        return this.valorIva;
    }

    public double calcularPrecioTotal() {
        double subtotal = Math.max(0.0, (precioVenta * cantidad) - descuento);
        this.precioTotal = subtotal + calcularValorIva();
        return this.precioTotal;
    }

    public int calcularDuracion() {
        return duracionEstimada * Math.max(1, cantidad);
    }

    public int getConsecutivo() { return consecutivo; }
    public void setConsecutivo(int consecutivo) { this.consecutivo = consecutivo; }
    public String getCodigoServicio() { return codigoServicio; }
    public void setCodigoServicio(String codigoServicio) { this.codigoServicio = codigoServicio; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }
    public double getPorcentajeIva() { return porcentajeIva; }
    public void setPorcentajeIva(double porcentajeIva) { this.porcentajeIva = porcentajeIva; }
    public double getValorIva() { return valorIva; }
    public void setValorIva(double valorIva) { this.valorIva = valorIva; }
    public double getPrecioConIva() { return precioConIva; }
    public void setPrecioConIva(double precioConIva) { this.precioConIva = precioConIva; }
    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }
    public double getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(double precioTotal) { this.precioTotal = precioTotal; }
    public String getDescripcionAplicada() { return descripcionAplicada; }
    public void setDescripcionAplicada(String descripcionAplicada) { this.descripcionAplicada = descripcionAplicada; }
    public LocalDateTime getFechaHoraInicio() { return fechaHoraInicio; }
    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) { this.fechaHoraInicio = fechaHoraInicio; }
    public LocalDateTime getFechaHoraFin() { return fechaHoraFin; }
    public void setFechaHoraFin(LocalDateTime fechaHoraFin) { this.fechaHoraFin = fechaHoraFin; }
    public int getDuracionEstimada() { return duracionEstimada; }
    public void setDuracionEstimada(int duracionEstimada) { this.duracionEstimada = duracionEstimada; }
}