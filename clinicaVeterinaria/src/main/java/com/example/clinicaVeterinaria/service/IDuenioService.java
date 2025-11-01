
package com.example.clinicaVeterinaria.service;

import com.example.clinicaVeterinaria.model.Duenio;
import java.util.List;


public interface IDuenioService {
    
    //Metodo create
    public void createDuenio(Duenio duenio);
    
    //Metodo Read - todas las mascotas
    public List <Duenio> readDuenios();
    
    //Metodo Read - una mascota
    public Duenio findDuenio(Long id);
    
    //Metodo Update
    public void editDuenio(Duenio duenio);
    
    //Metodo delete
    public void deleteDuenio(Long id);
}
