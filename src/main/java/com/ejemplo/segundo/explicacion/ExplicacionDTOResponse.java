package com.ejemplo.segundo.explicacion;

import com.ejemplo.segundo.dto.ReservaResponseDTO;
import com.ejemplo.segundo.model.Reserva;
import com.ejemplo.segundo.repository.ReservaRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//esplicacion del en ReservaService = public List<ReservaResponseDTO> findAll()

public class ExplicacionDTOResponse {
    private ReservaRepository reservaRepository;

    //parte larga
    public List<ReservaResponseDTO> findAll() {

        // 1. traes todas las reservas de la BD

        List<Reserva> reservas = reservaRepository.findAll();

        // 2. creas una lista vacía para los DTOs
        List<ReservaResponseDTO> dtos = new ArrayList<>();

        // 3. recorres cada reserva
        for (Reserva reserva : reservas) {
            // 4. conviertes cada reserva a DTO
            ReservaResponseDTO dto = ReservaResponseDTO.desde(reserva);
            // 5. la agregas a la lista
            dtos.add(dto);
        }

        // 6. retornas la lista de DTOs
        return dtos;
    }

//    parte corta

//    return reservaRepository.findAll()  // paso 1 → trae List<Reserva>
//            .stream()                        // paso 2 → prepara para recorrer
//            .map(ReservaResponseDTO::desde)  // paso 3 → convierte cada Reserva a DTO
//            .collect(Collectors.toList());   // paso 4 → junta todo en List<ReservaResponseDTO>
//
//



//    BD → [Reserva1, Reserva2, Reserva3]
//            ↓ .stream()
//    flujo de elementos uno por uno
//              ↓ .map(ReservaResponseDTO::desde)
//     [DTO1,    DTO2,    DTO3]
//            ↓ .collect(Collectors.toList())
//    List<ReservaResponseDTO> lista final
}
