package domain.model;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    private String codigo;
    private String nombre;
    private String icono;
    private List<Producto> productos = new ArrayList<>();
    private List<Servicio> servicios = new ArrayList<>();

    public Categoria() {
    }

    public Categoria(String codigo, String nombre, String icono) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.icono = icono;
    }

    public String obtenerDetalle() {
        return "Categoría [" + codigo + "] " + nombre + " | Ícono: " + icono;
    }

    public void agregarProducto(Producto producto) {
        if (producto != null && !productos.contains(producto)) {
            productos.add(producto);
        }
    }

    public void agregarServicio(Servicio servicio) {
        if (servicio != null && !servicios.contains(servicio)) {
            servicios.add(servicio);
        }
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getIcono() { return icono; }
    public void setIcono(String icono) { this.icono = icono; }
    public List<Producto> getProductos() { return productos; }
    public void setProductos(List<Producto> productos) { this.productos = productos; }
    public List<Servicio> getServicios() { return servicios; }
    public void setServicios(List<Servicio> servicios) { this.servicios = servicios; }
}