package com.ejemplo.segundo.service;


import com.ejemplo.segundo.dto.ReservaRequestDTO;
import com.ejemplo.segundo.dto.ReservaResponseDTO;
import com.ejemplo.segundo.model.Pasajero;
import com.ejemplo.segundo.model.Reserva;
import com.ejemplo.segundo.model.Vuelo;
import com.ejemplo.segundo.repository.PasajeroRepository;
import com.ejemplo.segundo.repository.ReservaRepository;
import com.ejemplo.segundo.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;

    @Autowired
    public ReservaService(ReservaRepository reservaRepository,
                          PasajeroRepository pasajeroRepository,
                          VueloRepository vueloRepository) {
        this.reservaRepository = reservaRepository;
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
    }

    public List<ReservaResponseDTO> findAll() {
        return reservaRepository.findAll()          // paso 1 → trae List<Reserva>
                .stream()                           // paso 2 → prepara para recorrer
                .map(ReservaResponseDTO::desde)     // paso 3 → convierte cada Reserva a DTO
                .collect(Collectors.toList());      // paso 4 → junta todo en List<ReservaResponseDTO>

    }

    public ReservaResponseDTO findById(Long id){
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if ( reserva == null) return null;
        return ReservaResponseDTO.desde(reserva);
    }




//    public Reserva save(Long pasajeroId, Long vueloId, Reserva reserva) {
//        Pasajero pasajero = pasajeroRepository.findById(pasajeroId)
//                .orElseThrow(() -> new RuntimeException("Pasajero no encontrado"));
//
//        Vuelo vuelo = vueloRepository.findById(vueloId)
//                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado"));
//
//        reserva.setPasajero(pasajero);
//        reserva.setVuelo(vuelo);
//
//        return reservaRepository.save(reserva);
//    }

    public ReservaResponseDTO save(ReservaRequestDTO dto) {
        Reserva reserva = new Reserva();
        reserva.setFechaReserva(dto.getFechaReserva());
        reserva.setClase(dto.getClase());
        reserva.setPasajero(pasajeroRepository.findById(dto.getPasajeroId())
                .orElseThrow(() -> new RuntimeException("Pasajero no encontrado")));
        reserva.setVuelo(vueloRepository.findById(dto.getVueloId())
                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado")));
        return ReservaResponseDTO.desde(reservaRepository.save(reserva));
    }

    public ReservaResponseDTO update(Long id, ReservaRequestDTO dto) {
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva == null) return null;
        reserva.setFechaReserva(dto.getFechaReserva());
        reserva.setClase(dto.getClase());
        reserva.setPasajero(pasajeroRepository.findById(dto.getPasajeroId())
                .orElseThrow(() -> new RuntimeException("Pasajero no encontrado")));
        reserva.setVuelo(vueloRepository.findById(dto.getVueloId())
                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado")));
        return ReservaResponseDTO.desde(reservaRepository.save(reserva));
    }

    public void delete(Long id) {
        reservaRepository.deleteById(id);
    }

}
