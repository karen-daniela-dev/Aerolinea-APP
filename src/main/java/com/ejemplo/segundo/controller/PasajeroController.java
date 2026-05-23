package com.ejemplo.segundo.controller;

import com.ejemplo.segundo.model.Pasajero;
import com.ejemplo.segundo.service.PasajeroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //recibe peticiones HTTP y responde JSON
@RequestMapping("/pasajeros")
public class PasajeroController {

    private final PasajeroService pasajeroService;

    @Autowired
    public PasajeroController(PasajeroService pasajeroService) {
        this.pasajeroService = pasajeroService;
    }

    @GetMapping
    public List<Pasajero> getAll() { //responde: GET http://localhost:8080/vuelos
        return pasajeroService.getAll();
    }

    @PostMapping
    public Pasajero create(@RequestBody Pasajero pasajero){
        return pasajeroService.save(pasajero);
    }

    @GetMapping("/id")
    public Pasajero getById(@PathVariable Long id){
        return pasajeroService.findById(id);
    }

    @PutMapping("/id")
    public Pasajero update(@PathVariable Long id, @RequestBody Pasajero pasajeroNew){
        return pasajeroService.updtae(id,pasajeroNew);

    }

    @DeleteMapping("/id")
    public void delete(@PathVariable Long id){
         pasajeroService.deleted(id);
    }


}
