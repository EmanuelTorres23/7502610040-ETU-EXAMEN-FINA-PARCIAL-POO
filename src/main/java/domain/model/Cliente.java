package domain.model;
import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;
    private String direccion;
    private List<Automotor> automotores = new ArrayList<>();

    public Cliente() {
    }

    public Cliente(String tipoDocumento, String numeroDocumento, String nombres, String apellidos,
                   String telefono, String correo, String direccion) {
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
    }

    public void agregarAutomotor(Automotor automotor) {
        if (automotor != null) {
            automotores.add(automotor);
        }
    }

    public String obtenerDatosContacto() {
        return nombreCompleto() + " (" + tipoDocumento + " " + numeroDocumento + ") | Tel: "
                + telefono + " | Correo: " + correo + " | Dir: " + direccion;
    }

    public String nombreCompleto() {
        return ((nombres != null ? nombres : "") + " " + (apellidos != null ? apellidos : "")).trim();
    }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }
    public String getNumeroDocumento() { return numeroDocumento; }
    public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public List<Automotor> getAutomotores() { return automotores; }
    public void setAutomotores(List<Automotor> automotores) { this.automotores = automotores; }
}