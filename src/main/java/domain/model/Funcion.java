package domain.model;

public class Funcion {
    private String codigo;
    private String nombre;
    private String descripcion;

    public Funcion() {
    }

    public Funcion(String codigo, String nombre, String descripcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String obtenerDescripcion() {
        return (codigo != null ? codigo + " - " : "")
                + (nombre != null ? nombre + ": " : "")
                + (descripcion != null ? descripcion : "");
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}