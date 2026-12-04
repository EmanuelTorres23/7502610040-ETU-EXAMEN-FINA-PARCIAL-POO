package domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private LocalDate fechaGeneracion;
    private List<Categoria> categorias = new ArrayList<>();
    private List<Producto> productos = new ArrayList<>();
    private List<Servicio> servicios = new ArrayList<>();

    public Catalogo() {
        this.fechaGeneracion = LocalDate.now();
    }

    public Catalogo(LocalDate fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public void agregarCategoria(Categoria categoria) {
        if (categoria != null && !categorias.contains(categoria)) {
            categorias.add(categoria);
        }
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

    public String generarCatalogo() {
        StringBuilder sb = new StringBuilder("Catálogo generado el " + fechaGeneracion + "\n");
        sb.append("Productos:\n");
        for (Producto p : productos) {
            sb.append("  - ").append(p.obtenerDetalle()).append("\n");
        }
        sb.append("Servicios:\n");
        for (Servicio s : servicios) {
            sb.append("  - ").append(s.obtenerDetalle()).append("\n");
        }
        return sb.toString().trim();
    }

    public String consultarCategorias() {
        if (categorias.isEmpty()) {
            return "No hay categorías registradas en el catálogo.";
        }
        StringBuilder sb = new StringBuilder("Categorías del catálogo:\n");
        for (Categoria c : categorias) {
            sb.append("  - ").append(c.obtenerDetalle()).append("\n");
        }
        return sb.toString().trim();
    }

    public void entregarACliente(String numeroDocumentoCliente) {
        System.out.println("Catálogo (" + fechaGeneracion + ") entregado al cliente con documento: " + numeroDocumentoCliente);
    }

    public LocalDate getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(LocalDate fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }
    public List<Categoria> getCategorias() { return categorias; }
    public void setCategorias(List<Categoria> categorias) { this.categorias = categorias; }
    public List<Producto> getProductos() { return productos; }
    public void setProductos(List<Producto> productos) { this.productos = productos; }
    public List<Servicio> getServicios() { return servicios; }
    public void setServicios(List<Servicio> servicios) { this.servicios = servicios; }
}