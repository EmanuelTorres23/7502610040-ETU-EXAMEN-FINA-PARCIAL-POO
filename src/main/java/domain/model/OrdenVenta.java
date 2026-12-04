package domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdenVenta {
    private String codigo;
    private LocalDate fechaSolicitud;
    private String tipo;
    private double valorTotal;
    private int totalCantidades;
    private int totalTiempoServicios;
    private Cliente cliente;
    private Automotor automotor;
    private Empleado empleado;
    private List<ItemOrdenProducto> itemsProducto = new ArrayList<>();
    private List<ItemOrdenServicio> itemsServicio = new ArrayList<>();

    public OrdenVenta() {
    }

    public OrdenVenta(String codigo, LocalDate fechaSolicitud, String tipo,
                      Cliente cliente, Automotor automotor, Empleado empleado) {
        this.codigo = codigo;
        this.fechaSolicitud = fechaSolicitud;
        this.tipo = tipo;
        this.cliente = cliente;
        this.automotor = automotor;
        this.empleado = empleado;
    }

    public void agregarItemProducto(ItemOrdenProducto item) {
        if (item != null) {
            itemsProducto.add(item);
            calcularTotales();
        }
    }

    public void agregarItemServicio(ItemOrdenServicio item) {
        if (item != null) {
            itemsServicio.add(item);
            calcularTotales();
        }
    }

    public void calcularTotales() {
        double sumaTotal = 0.0;
        int sumaCantidades = 0;
        int sumaTiempo = 0;

        for (ItemOrdenProducto ip : itemsProducto) {
            sumaTotal += ip.calcularPrecioTotal();
            sumaCantidades += ip.getCantidad();
        }
        for (ItemOrdenServicio is : itemsServicio) {
            sumaTotal += is.calcularPrecioTotal();
            sumaCantidades += is.getCantidad();
            sumaTiempo += is.calcularDuracion();
        }

        this.valorTotal = sumaTotal;
        this.totalCantidades = sumaCantidades;
        this.totalTiempoServicios = sumaTiempo;
    }

    public String obtenerDetalleProductos() {
        if (itemsProducto.isEmpty()) {
            return "Sin productos en la orden " + codigo;
        }
        StringBuilder sb = new StringBuilder("Productos orden [" + codigo + "]:\n");
        for (ItemOrdenProducto ip : itemsProducto) {
            sb.append("  - ").append(ip.getNombre()).append(" x").append(ip.getCantidad())
                    .append(" = ").append(ip.getPrecioTotal()).append("\n");
        }
        return sb.toString().trim();
    }

    public String obtenerDetalleServicios() {
        if (itemsServicio.isEmpty()) {
            return "Sin servicios en la orden " + codigo;
        }
        StringBuilder sb = new StringBuilder("Servicios orden [" + codigo + "]:\n");
        for (ItemOrdenServicio is : itemsServicio) {
            sb.append("  - ").append(is.getNombre()).append(" x").append(is.getCantidad())
                    .append(" (").append(is.calcularDuracion()).append(" min) = ").append(is.getPrecioTotal()).append("\n");
        }
        return sb.toString().trim();
    }

    public CopiaOrdenVenta generarCopiaCliente() {
        return new CopiaOrdenVenta(this.codigo, "CLIENTE", LocalDate.now(), false);
    }

    public void archivarOriginal() {
        calcularTotales();
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(LocalDate fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public int getTotalCantidades() { return totalCantidades; }
    public void setTotalCantidades(int totalCantidades) { this.totalCantidades = totalCantidades; }
    public int getTotalTiempoServicios() { return totalTiempoServicios; }
    public void setTotalTiempoServicios(int totalTiempoServicios) { this.totalTiempoServicios = totalTiempoServicios; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Automotor getAutomotor() { return automotor; }
    public void setAutomotor(Automotor automotor) { this.automotor = automotor; }
    public Empleado getEmpleado() { return empleado; }
    public void setEmpleado(Empleado empleado) { this.empleado = empleado; }
    public List<ItemOrdenProducto> getItemsProducto() { return itemsProducto; }
    public void setItemsProducto(List<ItemOrdenProducto> itemsProducto) { this.itemsProducto = itemsProducto; }
    public List<ItemOrdenServicio> getItemsServicio() { return itemsServicio; }
    public void setItemsServicio(List<ItemOrdenServicio> itemsServicio) { this.itemsServicio = itemsServicio; }
}