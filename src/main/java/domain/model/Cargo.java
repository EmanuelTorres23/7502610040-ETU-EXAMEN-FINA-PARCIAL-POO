package domain.model;

import java.util.ArrayList;
import java.util.List;

public class Cargo {
    private String codigo;
    private String nombre;
    private String descripcion;
    private List<Funcion> funciones = new ArrayList<>();

    public Cargo() {
    }

    public Cargo(String codigo, String nombre, String descripcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public void agregarFuncion(Funcion funcion) {
        if (funcion != null && !funciones.contains(funcion)) {
            funciones.add(funcion);
        }
    }

    public String describirFunciones() {
        if (funciones.isEmpty()) {
            return "Sin funciones asignadas al cargo " + nombre;
        }
        StringBuilder sb = new StringBuilder("Funciones del cargo " + nombre + ":\n");
        for (Funcion f : funciones) {
            sb.append("- ").append(f.obtenerDescripcion()).append("\n");
        }
        return sb.toString().trim();
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public List<Funcion> getFunciones() { return funciones; }
    public void setFunciones(List<Funcion> funciones) { this.funciones = funciones; }
}