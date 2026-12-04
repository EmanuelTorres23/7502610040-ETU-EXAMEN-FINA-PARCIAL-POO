package domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class NotaCorreccionPedido {
    private String codigo;
    private LocalDate fechaEmision;
    private LocalDate fechaMaximaEntrega;
    private LocalDate fechaMaxEntrega;
    private String codigoPedido;
    private String informacionEmpresa;
    private String informacionProveedor;
    private int totalLineas;
    private double totalPreciosCorrectos;
    private int totalUnidadesCorrectas;
    private double totalDescuentosCorrectos;
    private double totalPreciosIncorrectos;
    private int totalUnidadesIncorrectas;
    private double totalDescuentosIncorrectos;
    private double diferenciaPrecios;
    private int diferenciaUnidades;
    private double diferenciaDescuentos;
    private Pedido pedido;
    private List<ItemNotaCorreccion> items = new ArrayList<>();

    public NotaCorreccionPedido() {
    }

    public NotaCorreccionPedido(String codigo, LocalDate fechaEmision, LocalDate fechaMaximaEntrega,
                                String codigoPedido, String informacionEmpresa,
                                String informacionProveedor, Pedido pedido) {
        this.codigo = codigo;
        this.fechaEmision = fechaEmision;
        this.fechaMaximaEntrega = fechaMaximaEntrega;
        this.fechaMaxEntrega = fechaMaximaEntrega;
        this.codigoPedido = codigoPedido;
        this.informacionEmpresa = informacionEmpresa;
        this.informacionProveedor = informacionProveedor;
        this.pedido = pedido;
    }

    public void agregarItem(ItemNotaCorreccion item) {
        if (item != null) {
            items.add(item);
            calcularTotales();
        }
    }

    public void calcularTotales() {
        this.totalLineas = items.size();
        this.totalPreciosCorrectos = 0.0;
        this.totalUnidadesCorrectas = 0;
        this.totalDescuentosCorrectos = 0.0;
        this.totalPreciosIncorrectos = 0.0;
        this.totalUnidadesIncorrectas = 0;
        this.totalDescuentosIncorrectos = 0.0;

        for (ItemNotaCorreccion item : items) {
            this.totalPreciosCorrectos += item.getPrecioUnitario();
            this.totalUnidadesCorrectas += item.getUnidadesErradas();
            this.totalDescuentosCorrectos += item.getDescuento();
            this.totalPreciosIncorrectos += item.getPrecioErrado();
            this.totalUnidadesIncorrectas += item.getUnidadesErradas();
            this.totalDescuentosIncorrectos += item.getDescuentoErrado();
        }

        this.diferenciaPrecios = this.totalPreciosIncorrectos - this.totalPreciosCorrectos;
        this.diferenciaUnidades = this.totalUnidadesIncorrectas - this.totalUnidadesCorrectas;
        this.diferenciaDescuentos = this.totalDescuentosIncorrectos - this.totalDescuentosCorrectos;
    }

    public String obtenerDetalle() {
        return "Nota de Corrección [" + codigo + "] | Pedido: " + codigoPedido
                + " | Ítems: " + totalLineas + " | Dif. precios: " + diferenciaPrecios;
    }

    public String obtenerTotales() {
        return "Correctos: " + totalPreciosCorrectos + " | Incorrectos: " + totalPreciosIncorrectos
                + " | Dif. Descuentos: " + diferenciaDescuentos;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate fechaEmision) { this.fechaEmision = fechaEmision; }
    public LocalDate getFechaMaximaEntrega() { return fechaMaximaEntrega; }
    public void setFechaMaximaEntrega(LocalDate fechaMaximaEntrega) { this.fechaMaximaEntrega = fechaMaximaEntrega; }
    public LocalDate getFechaMaxEntrega() { return fechaMaxEntrega; }
    public void setFechaMaxEntrega(LocalDate fechaMaxEntrega) { this.fechaMaxEntrega = fechaMaxEntrega; }
    public String getCodigoPedido() { return codigoPedido; }
    public void setCodigoPedido(String codigoPedido) { this.codigoPedido = codigoPedido; }
    public String getInformacionEmpresa() { return informacionEmpresa; }
    public void setInformacionEmpresa(String informacionEmpresa) { this.informacionEmpresa = informacionEmpresa; }
    public String getInformacionProveedor() { return informacionProveedor; }
    public void setInformacionProveedor(String informacionProveedor) { this.informacionProveedor = informacionProveedor; }
    public int getTotalLineas() { return totalLineas; }
    public void setTotalLineas(int totalLineas) { this.totalLineas = totalLineas; }
    public double getTotalPreciosCorrectos() { return totalPreciosCorrectos; }
    public void setTotalPreciosCorrectos(double totalPreciosCorrectos) { this.totalPreciosCorrectos = totalPreciosCorrectos; }
    public int getTotalUnidadesCorrectas() { return totalUnidadesCorrectas; }
    public void setTotalUnidadesCorrectas(int totalUnidadesCorrectas) { this.totalUnidadesCorrectas = totalUnidadesCorrectas; }
    public double getTotalDescuentosCorrectos() { return totalDescuentosCorrectos; }
    public void setTotalDescuentosCorrectos(double totalDescuentosCorrectos) { this.totalDescuentosCorrectos = totalDescuentosCorrectos; }
    public double getTotalPreciosIncorrectos() { return totalPreciosIncorrectos; }
    public void setTotalPreciosIncorrectos(double totalPreciosIncorrectos) { this.totalPreciosIncorrectos = totalPreciosIncorrectos; }
    public int getTotalUnidadesIncorrectas() { return totalUnidadesIncorrectas; }
    public void setTotalUnidadesIncorrectas(int totalUnidadesIncorrectas) { this.totalUnidadesIncorrectas = totalUnidadesIncorrectas; }
    public double getTotalDescuentosIncorrectos() { return totalDescuentosIncorrectos; }
    public void setTotalDescuentosIncorrectos(double totalDescuentosIncorrectos) { this.totalDescuentosIncorrectos = totalDescuentosIncorrectos; }
    public double getDiferenciaPrecios() { return diferenciaPrecios; }
    public void setDiferenciaPrecios(double diferenciaPrecios) { this.diferenciaPrecios = diferenciaPrecios; }
    public int getDiferenciaUnidades() { return diferenciaUnidades; }
    public void setDiferenciaUnidades(int diferenciaUnidades) { this.diferenciaUnidades = diferenciaUnidades; }
    public double getDiferenciaDescuentos() { return diferenciaDescuentos; }
    public void setDiferenciaDescuentos(double diferenciaDescuentos) { this.diferenciaDescuentos = diferenciaDescuentos; }
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public List<ItemNotaCorreccion> getItems() { return items; }
    public void setItems(List<ItemNotaCorreccion> items) { this.items = items; }
}