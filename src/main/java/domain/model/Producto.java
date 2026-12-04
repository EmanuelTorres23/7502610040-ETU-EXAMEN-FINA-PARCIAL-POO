package domain.model;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private String descripcion;
    private double porcentajeIva;
    private boolean disponible;
    private String marca;
    private String unidadMedida;
    private int stock;
    private int stockMinimo;
    private Categoria categoria;

    public Producto() {
    }

    public Producto(String codigo, String nombre, double precio, String descripcion,
                    double porcentajeIva, boolean disponible, String marca,
                    String unidadMedida, int stock, int stockMinimo, Categoria categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.porcentajeIva = porcentajeIva;
        this.disponible = disponible;
        this.marca = marca;
        this.unidadMedida = unidadMedida;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.categoria = categoria;
    }

    public boolean estaPorAgotarse() {
        return stock <= stockMinimo;
    }

    public void actualizarStock(int unidades) {
        this.stock += unidades;
        if (this.stock < 0) {
            this.stock = 0;
        }
    }

    public double calcularPrecioVenta(double compraActual, double compraAnterior) {
        double base = compraActual > 0 ? compraActual : compraAnterior;
        return base * (1 + (porcentajeIva / 100.0));
    }

    public String obtenerDetalle() {
        String nomCat = (categoria != null) ? categoria.getNombre() : "Sin categoría";
        return "Producto [" + codigo + "] " + nombre + " (" + marca + ") | Cat: " + nomCat
                + " | Precio: " + precio + " | Stock: " + stock + " " + unidadMedida
                + " | Disponible: " + disponible;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public double getPorcentajeIva() { return porcentajeIva; }
    public void setPorcentajeIva(double porcentajeIva) { this.porcentajeIva = porcentajeIva; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getUnidadMedida() { return unidadMedida; }
    public void setUnidadMedida(String unidadMedida) { this.unidadMedida = unidadMedida; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}