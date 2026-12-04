package domain.model;

public class ItemNotaCorreccion {
    private int consecutivo;
    private String codigoProducto;
    private String marca;
    private String nombre;
    private double precioUnitario;
    private double iva;
    private double precioUnitarioConIva;
    private double descuento;
    private double precioTotalConIva;
    private double precioConIvaSinDescuento;
    private double precioErrado;
    private double diferenciaPrecio;
    private int unidadesErradas;
    private int diferenciaUnidades;
    private double descuentoErrado;
    private double diferenciaDescuento;
    private double precioTotalDiferencia;

    public ItemNotaCorreccion() {
    }

    public ItemNotaCorreccion(int consecutivo, String codigoProducto, String marca, String nombre,
                              double precioUnitario, double iva, double descuento,
                              double precioErrado, int unidadesErradas, double descuentoErrado) {
        this.consecutivo = consecutivo;
        this.codigoProducto = codigoProducto;
        this.marca = marca;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.iva = iva;
        this.descuento = descuento;
        this.precioErrado = precioErrado;
        this.unidadesErradas = unidadesErradas;
        this.descuentoErrado = descuentoErrado;
        this.precioUnitarioConIva = precioUnitario * (1 + (iva / 100.0));
        this.precioConIvaSinDescuento = precioUnitario * (1 + (iva / 100.0));
        this.precioTotalConIva = Math.max(0.0, precioUnitarioConIva - descuento);
        calcularDiferencias();
    }

    public void calcularDiferencias() {
        this.diferenciaPrecio = this.precioErrado - this.precioUnitario;
        this.diferenciaUnidades = this.unidadesErradas;
        this.diferenciaDescuento = this.descuentoErrado - this.descuento;
        this.precioTotalDiferencia = calcularPrecioTotalDiferencia();
    }

    public double calcularPrecioTotalDiferencia() {
        double diffUnitariaConIva = (this.precioErrado - this.precioUnitario) * (1 + (iva / 100.0));
        double diffDescuento = this.descuento - this.descuentoErrado;
        this.precioTotalDiferencia = (diffUnitariaConIva * Math.max(1, unidadesErradas)) + diffDescuento;
        return this.precioTotalDiferencia;
    }

    public int getConsecutivo() { return consecutivo; }
    public void setConsecutivo(int consecutivo) { this.consecutivo = consecutivo; }
    public String getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(String codigoProducto) { this.codigoProducto = codigoProducto; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }
    public double getIva() { return iva; }
    public void setIva(double iva) { this.iva = iva; }
    public double getPrecioUnitarioConIva() { return precioUnitarioConIva; }
    public void setPrecioUnitarioConIva(double precioUnitarioConIva) { this.precioUnitarioConIva = precioUnitarioConIva; }
    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }
    public double getPrecioTotalConIva() { return precioTotalConIva; }
    public void setPrecioTotalConIva(double precioTotalConIva) { this.precioTotalConIva = precioTotalConIva; }
    public double getPrecioConIvaSinDescuento() { return precioConIvaSinDescuento; }
    public void setPrecioConIvaSinDescuento(double precioConIvaSinDescuento) { this.precioConIvaSinDescuento = precioConIvaSinDescuento; }
    public double getPrecioErrado() { return precioErrado; }
    public void setPrecioErrado(double precioErrado) { this.precioErrado = precioErrado; }
    public double getDiferenciaPrecio() { return diferenciaPrecio; }
    public void setDiferenciaPrecio(double diferenciaPrecio) { this.diferenciaPrecio = diferenciaPrecio; }
    public int getUnidadesErradas() { return unidadesErradas; }
    public void setUnidadesErradas(int unidadesErradas) { this.unidadesErradas = unidadesErradas; }
    public int getDiferenciaUnidades() { return diferenciaUnidades; }
    public void setDiferenciaUnidades(int diferenciaUnidades) { this.diferenciaUnidades = diferenciaUnidades; }
    public double getDescuentoErrado() { return descuentoErrado; }
    public void setDescuentoErrado(double descuentoErrado) { this.descuentoErrado = descuentoErrado; }
    public double getDiferenciaDescuento() { return diferenciaDescuento; }
    public void setDiferenciaDescuento(double diferenciaDescuento) { this.diferenciaDescuento = diferenciaDescuento; }
    public double getPrecioTotalDiferencia() { return precioTotalDiferencia; }
    public void setPrecioTotalDiferencia(double precioTotalDiferencia) { this.precioTotalDiferencia = precioTotalDiferencia; }
}