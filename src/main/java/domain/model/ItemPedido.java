package domain.model;

public class ItemPedido {
    private int consecutivo;
    private String codigoProducto;
    private String nombre;
    private String marca;
    private int unidades;
    private double precioUnitario;
    private double iva;
    private double descuento;
    private boolean aceptado;

    public ItemPedido() {
    }

    public ItemPedido(int consecutivo, String codigoProducto, String nombre, String marca,
                      int unidades, double precioUnitario, double iva, double descuento, boolean aceptado) {
        this.consecutivo = consecutivo;
        this.codigoProducto = codigoProducto;
        this.nombre = nombre;
        this.marca = marca;
        this.unidades = unidades;
        this.precioUnitario = precioUnitario;
        this.iva = iva;
        this.descuento = descuento;
        this.aceptado = aceptado;
    }

    public boolean verificar(int unidadesRecibidas, double precioRecibido, double descuentoRecibido) {
        boolean mismasUnidades = this.unidades == unidadesRecibidas;
        boolean mismoPrecio = Double.compare(this.precioUnitario, precioRecibido) == 0;
        boolean mismoDescuento = Double.compare(this.descuento, descuentoRecibido) == 0;
        this.aceptado = mismasUnidades && mismoPrecio && mismoDescuento;
        return this.aceptado;
    }

    public double calcularPrecioTotal() {
        double subtotal = Math.max(0.0, (precioUnitario - descuento) * unidades);
        return subtotal * (1 + (iva / 100.0));
    }

    public int getConsecutivo() { return consecutivo; }
    public void setConsecutivo(int consecutivo) { this.consecutivo = consecutivo; }
    public String getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(String codigoProducto) { this.codigoProducto = codigoProducto; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public int getUnidades() { return unidades; }
    public void setUnidades(int unidades) { this.unidades = unidades; }
    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }
    public double getIva() { return iva; }
    public void setIva(double iva) { this.iva = iva; }
    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }
    public boolean isAceptado() { return aceptado; }
    public void setAceptado(boolean aceptado) { this.aceptado = aceptado; }
}