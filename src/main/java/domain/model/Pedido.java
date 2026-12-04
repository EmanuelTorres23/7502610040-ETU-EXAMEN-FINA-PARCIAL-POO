package domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String codigo;
    private LocalDate fechaPedido;
    private LocalDate fechaRecepcion;
    private String estado;
    private double valorTotal;
    private Proveedor proveedor;
    private Cotizacion cotizacion;
    private List<ItemPedido> items = new ArrayList<>();

    public Pedido() {
    }

    public Pedido(String codigo, LocalDate fechaPedido, LocalDate fechaRecepcion,
                  String estado, Proveedor proveedor, Cotizacion cotizacion) {
        this.codigo = codigo;
        this.fechaPedido = fechaPedido;
        this.fechaRecepcion = fechaRecepcion;
        this.estado = estado;
        this.proveedor = proveedor;
        this.cotizacion = cotizacion;
    }

    public void agregarItem(ItemPedido item) {
        if (item != null) {
            items.add(item);
            this.valorTotal = calcularValorPagar();
        }
    }

    public void registrarRecepcion(LocalDate fecha) {
        this.fechaRecepcion = fecha;
        this.estado = "RECIBIDO";
    }

    public boolean verificarProductos() {
        if (items.isEmpty()) {
            return false;
        }
        for (ItemPedido item : items) {
            if (!item.isAceptado()) {
                return false;
            }
        }
        return true;
    }

    public String consultarEstado() {
        return "Pedido [" + codigo + "] | Estado: " + estado + " | Valor total: " + valorTotal;
    }

    public double calcularValorPagar() {
        double suma = 0.0;
        for (ItemPedido item : items) {
            suma += item.calcularPrecioTotal();
        }
        this.valorTotal = suma;
        return this.valorTotal;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public LocalDate getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDate fechaPedido) { this.fechaPedido = fechaPedido; }
    public LocalDate getFechaRecepcion() { return fechaRecepcion; }
    public void setFechaRecepcion(LocalDate fechaRecepcion) { this.fechaRecepcion = fechaRecepcion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }
    public Cotizacion getCotizacion() { return cotizacion; }
    public void setCotizacion(Cotizacion cotizacion) { this.cotizacion = cotizacion; }
    public List<ItemPedido> getItems() { return items; }
    public void setItems(List<ItemPedido> items) { this.items = items; }
}