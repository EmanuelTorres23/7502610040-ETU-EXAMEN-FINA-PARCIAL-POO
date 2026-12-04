package domain.model;

import java.util.ArrayList;
import java.util.List;

public class AreaTrabajo {
    private String codigo;
    private String nombre;
    private String descripcion;
    private String estado;
    private List<Cubiculo> cubiculos = new ArrayList<>();

    public AreaTrabajo() {
    }

    public AreaTrabajo(String codigo, String nombre, String descripcion, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public void agregarCubiculo(Cubiculo cubiculo) {
        if (cubiculo != null && !cubiculos.contains(cubiculo)) {
            cubiculos.add(cubiculo);
        }
    }

    public String obtenerDetalle() {
        return "Área [" + codigo + "] " + nombre + " | Estado: " + estado + " | Desc: " + descripcion;
    }

    public boolean consultarDisponibilidad() {
        if ("DISPONIBLE".equalsIgnoreCase(estado) || "ACTIVA".equalsIgnoreCase(estado)) {
            return true;
        }
        for (Cubiculo c : cubiculos) {
            if (c.consultarDisponibilidad()) {
                return true;
            }
        }
        return false;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public List<Cubiculo> getCubiculos() { return cubiculos; }
    public void setCubiculos(List<Cubiculo> cubiculos) { this.cubiculos = cubiculos; }
}