package com.ejemplo.segundo.dto;

import com.ejemplo.segundo.model.ClaseAsiento;

import java.time.LocalDateTime;

//ReservaRequestDTO → lo que el CLIENTE ENVÍA
//
//En lugar de enviar objetos completos envía solo IDs:
//        {
//        "fechaReserva": "2026-06-01T09:00:00",
//        "clase": "ECONOMICA",
//        "pasajeroId": 1,    ← solo el ID, no el objeto
//         "vueloId": 1        ← solo el ID, no el objeto
//          }
//
//NO tiene @Entity, @Id ni ninguna anotación JPA
//Es una clase Java simple — solo datos

public class ReservaRequestDTO {

    private LocalDateTime fechaReserva;
    private ClaseAsiento clase;
    private Long pasajeroId;   // se recibe ID y no objeto entero
    private Long vueloId;


    //contructores y metodos

    public ReservaRequestDTO() {
    }

    public ReservaRequestDTO(LocalDateTime fechaReserva,
                             ClaseAsiento clase, Long pasajeroId,
                             Long vueloId) {
        this.fechaReserva = fechaReserva;
        this.clase = clase;
        this.pasajeroId = pasajeroId;
        this.vueloId = vueloId;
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

    public Long getVueloId() {
        return vueloId;
    }

    public void setVueloId(Long vueloId) {
        this.vueloId = vueloId;
    }
}
