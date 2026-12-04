package domain.model;

import java.time.LocalDate;

public class ComprobantePago {
    private String codigoTransaccion;
    private LocalDate fechaPago;
    private String datosCliente;
    private String datosProveedor;
    private String informacionPago;
    private double valorPagado;
    private String numeroCuentaEmpresa;
    private OrdenVenta ordenVenta;
    private Pedido pedido;

    public ComprobantePago() {
    }

    public ComprobantePago(String codigoTransaccion, LocalDate fechaPago, String datosCliente,
                           String datosProveedor, String informacionPago, double valorPagado,
                           String numeroCuentaEmpresa) {
        this.codigoTransaccion = codigoTransaccion;
        this.fechaPago = fechaPago;
        this.datosCliente = datosCliente;
        this.datosProveedor = datosProveedor;
        this.informacionPago = informacionPago;
        this.valorPagado = valorPagado;
        this.numeroCuentaEmpresa = numeroCuentaEmpresa;
    }

    public void generarComprobante() {
        System.out.println("Comprobante [" + codigoTransaccion + "] generado por valor: " + valorPagado);
    }

    public String obtenerCopia() {
        return "Comprobante [" + codigoTransaccion + "] | Fecha: " + fechaPago
                + " | Valor: " + valorPagado + " | Cuenta: " + numeroCuentaEmpresa
                + " | Info: " + informacionPago;
    }

    public String getCodigoTransaccion() { return codigoTransaccion; }
    public void setCodigoTransaccion(String codigoTransaccion) { this.codigoTransaccion = codigoTransaccion; }
    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate fechaPago) { this.fechaPago = fechaPago; }
    public String getDatosCliente() { return datosCliente; }
    public void setDatosCliente(String datosCliente) { this.datosCliente = datosCliente; }
    public String getDatosProveedor() { return datosProveedor; }
    public void setDatosProveedor(String datosProveedor) { this.datosProveedor = datosProveedor; }
    public String getInformacionPago() { return informacionPago; }
    public void setInformacionPago(String informacionPago) { this.informacionPago = informacionPago; }
    public double getValorPagado() { return valorPagado; }
    public void setValorPagado(double valorPagado) { this.valorPagado = valorPagado; }
    public String getNumeroCuentaEmpresa() { return numeroCuentaEmpresa; }
    public void setNumeroCuentaEmpresa(String numeroCuentaEmpresa) { this.numeroCuentaEmpresa = numeroCuentaEmpresa; }
    public OrdenVenta getOrdenVenta() { return ordenVenta; }
    public void setOrdenVenta(OrdenVenta ordenVenta) { this.ordenVenta = ordenVenta; }
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
}