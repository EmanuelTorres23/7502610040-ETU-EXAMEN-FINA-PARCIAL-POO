package domain.model;

public class Servicio {
    private String codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private String imagen;
    private boolean disponible;
    private double porcentajeIva;
    private int duracionEstimada;
    private Categoria categoria;

    public Servicio() {
    }

    public Servicio(String codigo, String nombre, String descripcion, double precio,
                    String imagen, boolean disponible, double porcentajeIva,
                    int duracionEstimada, Categoria categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.imagen = imagen;
        this.disponible = disponible;
        this.porcentajeIva = porcentajeIva;
        this.duracionEstimada = duracionEstimada;
        this.categoria = categoria;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public double calcularPrecioConIva() {
        return precio * (1 + (porcentajeIva / 100.0));
    }

    public String obtenerDetalle() {
        String nomCat = (categoria != null) ? categoria.getNombre() : "Sin categoría";
        return "Servicio [" + codigo + "] " + nombre + " | Cat: " + nomCat
                + " | Precio base: " + precio + " | Con IVA: " + calcularPrecioConIva()
                + " | Duración: " + duracionEstimada + " min | Disponible: " + disponible;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public double getPorcentajeIva() { return porcentajeIva; }
    public void setPorcentajeIva(double porcentajeIva) { this.porcentajeIva = porcentajeIva; }
    public int getDuracionEstimada() { return duracionEstimada; }
    public void setDuracionEstimada(int duracionEstimada) { this.duracionEstimada = duracionEstimada; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}