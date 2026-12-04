package domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ColaAtencion {
    private LocalDate fecha;
    private String estado;
    private List<TurnoCola> turnos = new ArrayList<>();

    public ColaAtencion() {
        this.fecha = LocalDate.now();
        this.estado = "ACTIVA";
    }

    public ColaAtencion(LocalDate fecha, String estado) {
        this.fecha = fecha;
        this.estado = estado;
    }

    public void encolarVehiculo(String placa, LocalDateTime horaLlegada) {
        int siguientePosicion = turnos.size() + 1;
        TurnoCola turno = new TurnoCola(siguientePosicion, horaLlegada, "EN_ESPERA", placa, this);
        turnos.add(turno);
    }

    public String obtenerSiguiente() {
        for (TurnoCola t : turnos) {
            if ("EN_ESPERA".equalsIgnoreCase(t.getEstado())) {
                return "Turno #" + t.getPosicion() + " | Placa: " + t.getPlacaVehiculo();
            }
        }
        return "No hay vehículos en espera.";
    }

    public void actualizarTurno() {
        for (TurnoCola t : turnos) {
            if ("EN_ATENCION".equalsIgnoreCase(t.getEstado())) {
                t.finalizarAtencion();
            }
        }
        for (TurnoCola t : turnos) {
            if ("EN_ESPERA".equalsIgnoreCase(t.getEstado())) {
                t.iniciarAtencion();
                break;
            }
        }
    }

    public String consultarOrdenLlegada() {
        if (turnos.isEmpty()) {
            return "Cola vacía para la fecha " + fecha;
        }
        StringBuilder sb = new StringBuilder("Orden de llegada (" + fecha + "):\n");
        for (TurnoCola t : turnos) {
            sb.append("  ").append(t.getPosicion()).append(". Placa: ")
                    .append(t.getPlacaVehiculo()).append(" | Hora: ").append(t.getHoraLlegada())
                    .append(" | Estado: ").append(t.getEstado()).append("\n");
        }
        return sb.toString().trim();
    }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public List<TurnoCola> getTurnos() { return turnos; }
    public void setTurnos(List<TurnoCola> turnos) { this.turnos = turnos; }
}