package domain.model;

import java.util.ArrayList;
import java.util.List;

public class Proveedor {
    private String nit;
    private String razonSocial;
    private String direccion;
    private String telefono;
    private String correo;
    private List<Producto> productos = new ArrayList<>();

    public Proveedor() {
    }

    public Proveedor(String nit, String razonSocial, String direccion,
                     String telefono, String correo) {
        this.nit = nit;
        this.razonSocial = razonSocial;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    public void agregarProducto(Producto producto) {
        if (producto != null && !productos.contains(producto)) {
            productos.add(producto);
        }
    }

    public String obtenerDatos() {
        return "Proveedor NIT " + nit + " | " + razonSocial
                + " | Dir: " + direccion + " | Tel: " + telefono + " | Correo: " + correo;
    }

    public double calcularValorPagar(double valorProductosCorrectos) {
        return Math.max(0.0, valorProductosCorrectos);
    }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public List<Producto> getProductos() { return productos; }
    public void setProductos(List<Producto> productos) { this.productos = productos; }
}