package domain.model;

public class Automotor {
    private String placa;
    private String marca;
    private String tipo;
    private String color;

    public Automotor() {
    }

    public Automotor(String placa, String marca, String tipo, String color) {
        this.placa = placa;
        this.marca = marca;
        this.tipo = tipo;
        this.color = color;
    }

    public String obtenerDetalle() {
        return "Placa: " + placa + " | " + obtenerMarcaTipo() + " | Color: " + color;
    }

    public String obtenerMarcaTipo() {
        return marca + " - " + tipo;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
}