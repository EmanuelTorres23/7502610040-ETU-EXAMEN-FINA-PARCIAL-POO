package domain.model;

import java.time.LocalDate;

public class RegistroInventario {
    private String codigoProducto;
    private int stock;
    private double precioCompraActual;
    private double precioCompraAnterior;
    private double precioVenta;
    private LocalDate fechaActualizacion;
    private Producto producto;

    public RegistroInventario() {
    }

    public RegistroInventario(String codigoProducto, int stock, double precioCompraActual,
                              double precioCompraAnterior, double precioVenta, LocalDate fechaActualizacion) {
        this.codigoProducto = codigoProducto;
        this.stock = stock;
        this.precioCompraActual = precioCompraActual;
        this.precioCompraAnterior = precioCompraAnterior;
        this.precioVenta = precioVenta;
        this.fechaActualizacion = fechaActualizacion;
    }

    public void actualizarStock(int unidades) {
        this.stock += unidades;
        if (this.stock < 0) {
            this.stock = 0;
        }
        this.fechaActualizacion = LocalDate.now();
        if (this.producto != null) {
            this.producto.setStock(this.stock);
        }
    }

    public double calcularNuevoPrecioVenta() {
        double base = precioCompraActual > 0 ? precioCompraActual : precioCompraAnterior;
        double iva = (producto != null) ? producto.getPorcentajeIva() : 0.0;
        this.precioVenta = base * (1 + (iva / 100.0));
        return this.precioVenta;
    }

    public String getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(String codigoProducto) { this.codigoProducto = codigoProducto; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public double getPrecioCompraActual() { return precioCompraActual; }
    public void setPrecioCompraActual(double precioCompraActual) { this.precioCompraActual = precioCompraActual; }
    public double getPrecioCompraAnterior() { return precioCompraAnterior; }
    public void setPrecioCompraAnterior(double precioCompraAnterior) { this.precioCompraAnterior = precioCompraAnterior; }
    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }
    public LocalDate getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDate fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
}