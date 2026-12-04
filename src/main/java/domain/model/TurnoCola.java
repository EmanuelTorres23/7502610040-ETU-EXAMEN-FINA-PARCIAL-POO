package domain.model;

import java.time.LocalDateTime;

public class TurnoCola {
    private int posicion;
    private LocalDateTime horaLlegada;
    private String estado;
    private String placaVehiculo;
    private ColaAtencion colaAtencion;

    public TurnoCola() {
    }

    public TurnoCola(int posicion, LocalDateTime horaLlegada, String estado,
                     String placaVehiculo, ColaAtencion colaAtencion) {
        this.posicion = posicion;
        this.horaLlegada = horaLlegada;
        this.estado = estado;
        this.placaVehiculo = placaVehiculo;
        this.colaAtencion = colaAtencion;
    }

    public void iniciarAtencion() {
        this.estado = "EN_ATENCION";
    }

    public void finalizarAtencion() {
        this.estado = "ATENDIDO";
    }

    public void notificarCliente() {
        System.out.println("Notificación: turno #" + posicion + " (Vehículo " + placaVehiculo + ") está en estado " + estado);
    }

    public int getPosicion() { return posicion; }
    public void setPosicion(int posicion) { this.posicion = posicion; }
    public LocalDateTime getHoraLlegada() { return horaLlegada; }
    public void setHoraLlegada(LocalDateTime horaLlegada) { this.horaLlegada = horaLlegada; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getPlacaVehiculo() { return placaVehiculo; }
    public void setPlacaVehiculo(String placaVehiculo) { this.placaVehiculo = placaVehiculo; }
    public ColaAtencion getColaAtencion() { return colaAtencion; }
    public void setColaAtencion(ColaAtencion colaAtencion) { this.colaAtencion = colaAtencion; }
}