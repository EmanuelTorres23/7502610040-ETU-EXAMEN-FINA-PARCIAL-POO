package domain.model;

public class ItemOrdenProducto {
    private int consecutivo;
    private String codigoProducto;
    private String nombre;
    private double precioVenta;
    private double porcentajeIva;
    private int cantidad;
    private double valorIva;
    private double precioConIva;
    private double descuento;
    private double precioTotal;

    public ItemOrdenProducto() {
    }

    public ItemOrdenProducto(int consecutivo, String codigoProducto, String nombre,
                             double precioVenta, double porcentajeIva, int cantidad, double descuento) {
        this.consecutivo = consecutivo;
        this.codigoProducto = codigoProducto;
        this.nombre = nombre;
        this.precioVenta = precioVenta;
        this.porcentajeIva = porcentajeIva;
        this.cantidad = cantidad;
        this.descuento = descuento;
        this.valorIva = calcularValorIva();
        this.precioConIva = precioVenta + (precioVenta * (porcentajeIva / 100.0));
        this.precioTotal = calcularPrecioTotal();
    }

    public double calcularValorIva() {
        double subtotalConDescuento = Math.max(0.0, (precioVenta * cantidad) - descuento);
        this.valorIva = subtotalConDescuento * (porcentajeIva / 100.0);
        return this.valorIva;
    }

    public double calcularPrecioTotal() {
        double subtotalConDescuento = Math.max(0.0, (precioVenta * cantidad) - descuento);
        this.precioTotal = subtotalConDescuento + calcularValorIva();
        return this.precioTotal;
    }

    public int getConsecutivo() { return consecutivo; }
    public void setConsecutivo(int consecutivo) { this.consecutivo = consecutivo; }
    public String getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(String codigoProducto) { this.codigoProducto = codigoProducto; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }
    public double getPorcentajeIva() { return porcentajeIva; }
    public void setPorcentajeIva(double porcentajeIva) { this.porcentajeIva = porcentajeIva; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public double getValorIva() { return valorIva; }
    public void setValorIva(double valorIva) { this.valorIva = valorIva; }
    public double getPrecioConIva() { return precioConIva; }
    public void setPrecioConIva(double precioConIva) { this.precioConIva = precioConIva; }
    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }
    public double getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(double precioTotal) { this.precioTotal = precioTotal; }
}