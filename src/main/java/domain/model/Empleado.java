package domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Empleado {
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private String genero;
    private String correo;
    private String direccion;
    private String telefono;
    private boolean disponible;
    private List<Contrato> contratos = new ArrayList<>();

    public Empleado() {
    }

    public Empleado(String tipoDocumento, String numeroDocumento, String nombres, String apellidos,
                    LocalDate fechaNacimiento, String genero, String correo, String direccion,
                    String telefono, boolean disponible) {
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;
        this.correo = correo;
        this.direccion = direccion;
        this.telefono = telefono;
        this.disponible = disponible;
    }

    public void agregarContrato(Contrato contrato) {
        if (contrato != null) {
            contratos.add(contrato);
        }
    }

    public String obtenerInformacionPersonal() {
        return tipoDocumento + " " + numeroDocumento + " | " + nombreCompleto()
                + " | Nac: " + fechaNacimiento + " | Género: " + genero
                + " | Tel: " + telefono + " | Correo: " + correo + " | Dir: " + direccion;
    }

    public String nombreCompleto() {
        return ((nombres != null ? nombres : "") + " " + (apellidos != null ? apellidos : "")).trim();
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public void informarCatalogo(String numeroDocumentoCliente) {
        System.out.println("Empleado " + nombreCompleto() + " informa catálogo al cliente doc: " + numeroDocumentoCliente);
    }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }
    public String getNumeroDocumento() { return numeroDocumento; }
    public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public List<Contrato> getContratos() { return contratos; }
    public void setContratos(List<Contrato> contratos) { this.contratos = contratos; }
}