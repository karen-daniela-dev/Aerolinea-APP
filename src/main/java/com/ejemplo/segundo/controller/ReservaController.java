package com.ejemplo.segundo.controller;


import com.ejemplo.segundo.dto.ReservaRequestDTO;
import com.ejemplo.segundo.dto.ReservaResponseDTO;

import com.ejemplo.segundo.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    @Autowired
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping
    public List<ReservaResponseDTO> getAll() {
        return reservaService.findAll();
    }
    @GetMapping("/{id}")
    public ReservaResponseDTO getById(@PathVariable Long id) {
        return reservaService.findById(id);
    }

    @PostMapping
    public ReservaResponseDTO create(@RequestBody ReservaRequestDTO reserva) {
        return reservaService.save(reserva);
    }
    @PutMapping("/{id}")
    public ReservaResponseDTO update(@PathVariable Long id,
                                     @RequestBody ReservaRequestDTO dto) {
        return reservaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        reservaService.delete(id);
    }
}
