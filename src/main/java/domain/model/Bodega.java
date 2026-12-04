package domain.model;

import java.util.ArrayList;
import java.util.List;

public class Bodega {
    private String codigo;
    private String nombre;
    private String ubicacion;
    private List<RegistroInventario> registros = new ArrayList<>();

    public Bodega() {
    }

    public Bodega(String codigo, String nombre, String ubicacion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public void almacenarProducto(String codigoProducto, String unidades, int cantidad) {
        for (RegistroInventario r : registros) {
            if (codigoProducto != null && codigoProducto.equals(r.getCodigoProducto())) {
                r.actualizarStock(cantidad);
                return;
            }
        }
        RegistroInventario nuevo = new RegistroInventario(
                codigoProducto, cantidad, 0.0, 0.0, 0.0, java.time.LocalDate.now()
        );
        registros.add(nuevo);
    }

    public void retirarProducto(String codigoProducto, int cantidad) {
        for (RegistroInventario r : registros) {
            if (codigoProducto != null && codigoProducto.equals(r.getCodigoProducto())) {
                r.actualizarStock(-Math.abs(cantidad));
                return;
            }
        }
    }

    public String consultarProductosPorAgotarse() {
        StringBuilder sb = new StringBuilder("Productos por agotarse en bodega " + nombre + ":\n");
        boolean hay = false;
        for (RegistroInventario r : registros) {
            if (r.getStock() <= 5) {
                sb.append("  - Código: ").append(r.getCodigoProducto())
                        .append(" | Stock actual: ").append(r.getStock()).append("\n");
                hay = true;
            }
        }
        if (!hay) {
            return "No hay productos por agotarse en la bodega " + nombre;
        }
        return sb.toString().trim();
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public List<RegistroInventario> getRegistros() { return registros; }
    public void setRegistros(List<RegistroInventario> registros) { this.registros = registros; }
}