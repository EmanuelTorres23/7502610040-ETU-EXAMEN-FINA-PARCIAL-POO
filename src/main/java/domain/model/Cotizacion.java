package domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cotizacion {
    private String codigo;
    private LocalDate fechaEmision;
    private LocalDate fechaExpiracion;
    private int tiempoMaximoEntrega;
    private String estado;
    private int totalLineas;
    private double totalPreciosUnitarios;
    private double totalIva;
    private double totalConIva;
    private double totalDescuentos;
    private double totalPreciosConIvaDescuento;
    private Cliente cliente;
    private Empleado empleado;
    private List<ItemCotizacion> items = new ArrayList<>();

    public Cotizacion() {
    }

    public Cotizacion(String codigo, LocalDate fechaEmision, LocalDate fechaExpiracion,
                      int tiempoMaximoEntrega, String estado, Cliente cliente, Empleado empleado) {
        this.codigo = codigo;
        this.fechaEmision = fechaEmision;
        this.fechaExpiracion = fechaExpiracion;
        this.tiempoMaximoEntrega = tiempoMaximoEntrega;
        this.estado = estado;
        this.cliente = cliente;
        this.empleado = empleado;
    }

    public void agregarItem(ItemCotizacion item) {
        if (item != null) {
            items.add(item);
            calcularTotales();
        }
    }

    public void calcularTotales() {
        this.totalLineas = items.size();
        this.totalPreciosUnitarios = 0.0;
        this.totalIva = 0.0;
        this.totalConIva = 0.0;
        this.totalDescuentos = 0.0;
        this.totalPreciosConIvaDescuento = 0.0;

        for (ItemCotizacion item : items) {
            this.totalPreciosUnitarios += item.getPrecioUnitario();
            this.totalIva += item.calcularIva();
            this.totalConIva += item.calcularPrecioConIvaSinDescuento();
            this.totalDescuentos += item.getDescuento();
            this.totalPreciosConIvaDescuento += item.calcularPrecioConIvaConDescuento();
        }
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public boolean estaVigente(LocalDate fecha) {
        if (fecha == null || fechaEmision == null) {
            return false;
        }
        boolean despuesInicio = !fecha.isBefore(fechaEmision);
        boolean antesFin = (fechaExpiracion == null) || !fecha.isAfter(fechaExpiracion);
        return despuesInicio && antesFin;
    }

    public String obtenerDetalle() {
        return "Cotización [" + codigo + "] | Estado: " + estado
                + " | Ítems: " + totalLineas + " | Total con IVA y desc.: " + totalPreciosConIvaDescuento;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate fechaEmision) { this.fechaEmision = fechaEmision; }
    public LocalDate getFechaExpiracion() { return fechaExpiracion; }
    public void setFechaExpiracion(LocalDate fechaExpiracion) { this.fechaExpiracion = fechaExpiracion; }
    public int getTiempoMaximoEntrega() { return tiempoMaximoEntrega; }
    public void setTiempoMaximoEntrega(int tiempoMaximoEntrega) { this.tiempoMaximoEntrega = tiempoMaximoEntrega; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getTotalLineas() { return totalLineas; }
    public void setTotalLineas(int totalLineas) { this.totalLineas = totalLineas; }
    public double getTotalPreciosUnitarios() { return totalPreciosUnitarios; }
    public void setTotalPreciosUnitarios(double totalPreciosUnitarios) { this.totalPreciosUnitarios = totalPreciosUnitarios; }
    public double getTotalIva() { return totalIva; }
    public void setTotalIva(double totalIva) { this.totalIva = totalIva; }
    public double getTotalConIva() { return totalConIva; }
    public void setTotalConIva(double totalConIva) { this.totalConIva = totalConIva; }
    public double getTotalDescuentos() { return totalDescuentos; }
    public void setTotalDescuentos(double totalDescuentos) { this.totalDescuentos = totalDescuentos; }
    public double getTotalPreciosConIvaDescuento() { return totalPreciosConIvaDescuento; }
    public void setTotalPreciosConIvaDescuento(double totalPreciosConIvaDescuento) { this.totalPreciosConIvaDescuento = totalPreciosConIvaDescuento; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Empleado getEmpleado() { return empleado; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }
    public List<ItemCotizacion> getItems() { return items; }
    public void setItems(List<ItemCotizacion> items) { this.items = items; }
}