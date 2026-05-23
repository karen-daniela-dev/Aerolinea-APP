package com.ejemplo.segundo.dto;

import com.ejemplo.segundo.model.ClaseAsiento;
import com.ejemplo.segundo.model.Reserva;

import java.time.LocalDateTime;

public class ReservaResponseDTO {

    private Long id;
    private LocalDateTime fechaReserva;
    private ClaseAsiento clase;

    private Long pasajeroId;
    private String pasajeroNombre;

    private Long vueloId;
    private String vueloOrigen;
    private String vueloDestino;


    // contructor y Getts ,setts
    public ReservaResponseDTO() {}

    public ReservaResponseDTO(Long id, LocalDateTime fechaReserva,
                              ClaseAsiento clase, Long pasajeroId,
                              String pasajeroNombre, Long vueloId,
                              String vueloOrigen, String vueloDestino) {
        this.id = id;
        this.fechaReserva = fechaReserva;
        this.clase = clase;
        this.pasajeroId = pasajeroId;
        this.pasajeroNombre = pasajeroNombre;
        this.vueloId = vueloId;
        this.vueloOrigen = vueloOrigen;
        this.vueloDestino = vueloDestino;
    }

    // Método estático desde()
    public static ReservaResponseDTO desde (Reserva reserva) {
        return new ReservaResponseDTO( //está instanciando Y retornando al mismo tiempo
                reserva.getId(), //estos parametros van directo al constructor
                reserva.getFechaReserva(),
                reserva.getClase(),
                reserva.getPasajero().getId(),
                reserva.getPasajero().getNombre() + " " +
                        reserva.getPasajero().getApellido(),
                reserva.getVuelo().getId(),
                reserva.getVuelo().getOrigen(),
                reserva.getVuelo().getDestino()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public ClaseAsiento getClase() {
        return clase;
    }

    public void setClase(ClaseAsiento clase) {
        this.clase = clase;
    }

    public Long getPasajeroId() {
        return pasajeroId;
    }

    public void setPasajeroId(Long pasajeroId) {
        this.pasajeroId = pasajeroId;
    }

    public String getPasajeroNombre() {
        return pasajeroNombre;
    }

    public void setPasajeroNombre(String pasajeroNombre) {
        this.pasajeroNombre = pasajeroNombre;
    }

    public Long getVueloId() {
        return vueloId;
    }

    public void setVueloId(Long vueloId) {
        this.vueloId = vueloId;
    }

    public String getVueloOrigen() {
        return vueloOrigen;
    }

    public void setVueloOrigen(String vueloOrigen) {
        this.vueloOrigen = vueloOrigen;
    }

    public String getVueloDestino() {
        return vueloDestino;
    }

    public void setVueloDestino(String vueloDestino) {
        this.vueloDestino = vueloDestino;
    }
}
