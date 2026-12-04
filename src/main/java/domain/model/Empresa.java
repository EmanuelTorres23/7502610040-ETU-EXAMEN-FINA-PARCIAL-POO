package domain.model;

import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private String nit;
    private String razonSocial;
    private String direccion;
    private String telefono;
    private String correo;
    private List<Empleado> empleados = new ArrayList<>();
    private List<AreaTrabajo> areasTrabajo = new ArrayList<>();
    private List<Bodega> bodegas = new ArrayList<>();
    private List<ColaAtencion> colasAtencion = new ArrayList<>();

    public Empresa() {
    }

    public Empresa(String nit, String razonSocial, String direccion,
                   String telefono, String correo) {
        this.nit = nit;
        this.razonSocial = razonSocial;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String obtenerInformacion() {
        return "Empresa NIT " + nit + " | " + razonSocial
                + " | Dir: " + direccion + " | Tel: " + telefono + " | Correo: " + correo;
    }

    public void agregarEmpleado(Empleado empleado) {
        if (empleado != null && !empleados.contains(empleado)) {
            empleados.add(empleado);
        }
    }

    public void agregarAreaTrabajo(AreaTrabajo area) {
        if (area != null && !areasTrabajo.contains(area)) {
            areasTrabajo.add(area);
        }
    }

    public void agregarBodega(Bodega bodega) {
        if (bodega != null && !bodegas.contains(bodega)) {
            bodegas.add(bodega);
        }
    }

    public void agregarColaAtencion(ColaAtencion cola) {
        if (cola != null && !colasAtencion.contains(cola)) {
            colasAtencion.add(cola);
        }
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
    public List<Empleado> getEmpleados() { return empleados; }
    public void setEmpleados(List<Empleado> empleados) { this.empleados = empleados; }
    public List<AreaTrabajo> getAreasTrabajo() { return areasTrabajo; }
    public void setAreasTrabajo(List<AreaTrabajo> areasTrabajo) { this.areasTrabajo = areasTrabajo; }
    public List<Bodega> getBodegas() { return bodegas; }
    public void setBodegas(List<Bodega> bodegas) { this.bodegas = bodegas; }
    public List<ColaAtencion> getColasAtencion() { return colasAtencion; }
    public void setColasAtencion(List<ColaAtencion> colasAtencion) { this.colasAtencion = colasAtencion; }
}