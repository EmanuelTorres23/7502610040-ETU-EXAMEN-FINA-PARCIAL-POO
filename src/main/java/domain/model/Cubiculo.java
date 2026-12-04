package domain.model;

public class Cubiculo {
    private String codigo;
    private String nombre;
    private String area;
    private String estado;
    private AreaTrabajo areaTrabajo;

    public Cubiculo() {
    }

    public Cubiculo(String codigo, String nombre, String area, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.area = area;
        this.estado = estado;
    }

    public boolean consultarDisponibilidad() {
        return "DISPONIBLE".equalsIgnoreCase(estado) || "LIBRE".equalsIgnoreCase(estado);
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public String obtenerDetalle() {
        return "Cubículo [" + codigo + "] " + nombre + " | Área: " + area + " | Estado: " + estado;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public AreaTrabajo getAreaTrabajo() { return areaTrabajo; }
    public void setAreaTrabajo(AreaTrabajo areaTrabajo) { this.areaTrabajo = areaTrabajo; }
}