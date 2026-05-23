package com.ejemplo.segundo.controller;

import com.ejemplo.segundo.model.Vuelo;
import com.ejemplo.segundo.service.VueloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vuelos")
public class VueloController {

    private final VueloService vueloService;

    @Autowired
    public VueloController(VueloService vueloService){
        this.vueloService = vueloService;
    }

    @GetMapping
    public List<Vuelo> getAll() {
        return vueloService.findAll();
    }

    @PostMapping
    public Vuelo create(@RequestBody Vuelo vuelo) {
        return vueloService.save(vuelo);
    }
    @GetMapping("/{id}")
    public Vuelo getById(@PathVariable Long id) {
        return vueloService.findById(id);
    }



    @PutMapping("/{id}")
    public Vuelo update(@PathVariable Long id, @RequestBody Vuelo datos) {
        return vueloService.update(id, datos);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vueloService.delete(id);
    }

}
