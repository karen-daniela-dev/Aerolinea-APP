package com.ejemplo.segundo.service;

import com.ejemplo.segundo.model.Pasajero;
import com.ejemplo.segundo.model.Vuelo;
import com.ejemplo.segundo.repository.PasajeroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasajeroService {

    private final PasajeroRepository pasajeroRepository; //lo que nececesita

    @Autowired
    public PasajeroService(PasajeroRepository pasajeroRepository1){ // busca en contenedor (IoC) bean por tipo
        this.pasajeroRepository = pasajeroRepository1;
    }

    public List<Pasajero> getAll(){
        return pasajeroRepository.findAll();
    }

    public Pasajero save(Pasajero pasajero){
        return pasajeroRepository.save(pasajero);
    }

    public Pasajero findById (Long id){
        return pasajeroRepository.findById(id).orElse(null);
    }

    public Pasajero updtae (long id, Pasajero pasajeroNew){
        Pasajero pasajeroOld = pasajeroRepository.findById(id).orElse(null);
        if(pasajeroOld == null) return null;
        pasajeroOld.setNombre(pasajeroNew.getNombre());
        pasajeroOld.setApellido(pasajeroNew.getApellido());
        pasajeroOld.setDocumento(pasajeroNew.getDocumento());
        pasajeroOld.setEmail(pasajeroNew.getEmail());
        return pasajeroRepository.save(pasajeroOld); //pasajero existente, PERO setiado
    }

    public void deleted(long id){
        pasajeroRepository.deleteById(id);
    }

}
