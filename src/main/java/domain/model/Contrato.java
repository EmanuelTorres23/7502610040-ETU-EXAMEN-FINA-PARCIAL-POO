package domain.model;

import java.time.LocalDate;

public class Contrato {
    private String codigo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double sueldoBase;
    private String horarioTrabajo;
    private Cargo cargo;

    public Contrato() {
    }

    public Contrato(String codigo, LocalDate fechaInicio, LocalDate fechaFin,
                    double sueldoBase, String horarioTrabajo, Cargo cargo) {
        this.codigo = codigo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.sueldoBase = sueldoBase;
        this.horarioTrabajo = horarioTrabajo;
        this.cargo = cargo;
    }

    public String obtenerDetalle() {
        String nombreCargo = (cargo != null) ? cargo.getNombre() : "Sin cargo";
        return "Contrato [" + codigo + "] | Cargo: " + nombreCargo
                + " | Inicio: " + fechaInicio + " | Fin: " + fechaFin
                + " | Sueldo base: " + sueldoBase + " | Horario: " + horarioTrabajo;
    }

    public boolean esVigente(LocalDate fecha) {
        if (fecha == null || fechaInicio == null) {
            return false;
        }
        boolean despuesOIgualInicio = !fecha.isBefore(fechaInicio);
        boolean antesOIgualFin = (fechaFin == null) || !fecha.isAfter(fechaFin);
        return despuesOIgualInicio && antesOIgualFin;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public double getSueldoBase() { return sueldoBase; }
    public void setSueldoBase(double sueldoBase) { this.sueldoBase = sueldoBase; }
    public String getHorarioTrabajo() { return horarioTrabajo; }
    public void setHorarioTrabajo(String horarioTrabajo) { this.horarioTrabajo = horarioTrabajo; }
    public Cargo getCargo() { return cargo; }
    public void setCargo(Cargo cargo) { this.cargo = cargo; }
}