
package com.example.clinicaVeterinaria.service;

import com.example.clinicaVeterinaria.model.Duenio;
import com.example.clinicaVeterinaria.repository.IDuenioRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DuenioService implements IDuenioService{
    
    @Autowired 
    private IDuenioRepository duenioRepository;

    @Override
    public void createDuenio(Duenio duenio) {
        duenioRepository.save(duenio);
    }

    @Override
    public List<Duenio> readDuenios() {
        List <Duenio> listaDuenios = duenioRepository.findAll();
        return listaDuenios;
    }

    @Override
    public Duenio findDuenio(Long id) {
        Duenio duenio=duenioRepository.findById(id).orElse(null);
        return duenio;
    }

    @Override
    public void editDuenio(Duenio duenio) {
        
        this.createDuenio(duenio);
    }

    @Override
    public void deleteDuenio(Long id) {
        duenioRepository.deleteById(id);
    }
    
}
