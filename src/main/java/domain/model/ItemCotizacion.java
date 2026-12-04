package domain.model;

public class ItemCotizacion {
    private int consecutivo;
    private String codigoProducto;
    private String nombre;
    private String marca;
    private String descripcion;
    private int tiempoGarantia;
    private double precioUnitario;
    private double descuento;
    private double iva;
    private double precioConIvaSinDescuento;
    private double precioConIvaConDescuento;

    public ItemCotizacion() {
    }

    public ItemCotizacion(int consecutivo, String codigoProducto, String nombre, String marca,
                          String descripcion, int tiempoGarantia, double precioUnitario,
                          double descuento, double iva) {
        this.consecutivo = consecutivo;
        this.codigoProducto = codigoProducto;
        this.nombre = nombre;
        this.marca = marca;
        this.descripcion = descripcion;
        this.tiempoGarantia = tiempoGarantia;
        this.precioUnitario = precioUnitario;
        this.descuento = descuento;
        this.iva = iva;
        this.precioConIvaSinDescuento = calcularPrecioConIvaSinDescuento();
        this.precioConIvaConDescuento = calcularPrecioConIvaConDescuento();
    }

    public double calcularIva() {
        double base = Math.max(0.0, precioUnitario - descuento);
        return base * (iva / 100.0);
    }

    public double calcularPrecioConIvaSinDescuento() {
        return precioUnitario * (1 + (iva / 100.0));
    }

    public double calcularPrecioConIvaConDescuento() {
        double base = Math.max(0.0, precioUnitario - descuento);
        return base * (1 + (iva / 100.0));
    }

    public int getConsecutivo() { return consecutivo; }
    public void setConsecutivo(int consecutivo) { this.consecutivo = consecutivo; }
    public String getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(String codigoProducto) { this.codigoProducto = codigoProducto; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getTiempoGarantia() { return tiempoGarantia; }
    public void setTiempoGarantia(int tiempoGarantia) { this.tiempoGarantia = tiempoGarantia; }
    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }
    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }
    public double getIva() { return iva; }
    public void setIva(double iva) { this.iva = iva; }
    public double getPrecioConIvaSinDescuento() { return precioConIvaSinDescuento; }
    public void setPrecioConIvaSinDescuento(double precioConIvaSinDescuento) { this.precioConIvaSinDescuento = precioConIvaSinDescuento; }
    public double getPrecioConIvaConDescuento() { return precioConIvaConDescuento; }
    public void setPrecioConIvaConDescuento(double precioConIvaConDescuento) { this.precioConIvaConDescuento = precioConIvaConDescuento; }
}