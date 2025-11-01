
package com.example.clinicaVeterinaria.service;

import com.example.clinicaVeterinaria.dto.DuenioMascotaDTO;
import com.example.clinicaVeterinaria.model.Mascota;
import java.util.List;


public interface IMascotaService {
    
    //Metodo create
    public void createMascota(Mascota mascota);
    
    //Metodo Read - todas las mascotas
    public List <Mascota> readMascotas();
    
    //Metodo Read - una mascota
    public Mascota findMascota(Long id_mascota);
    
    //Metodo Update
    public void editMascota(Mascota masco);
    
    //Metodo delete
    public void deleteMascota(Long id_mascota);
    
    //Metodo para obtener todas las mascotas de especie perro y raza caniche
    public List <Mascota> getCaniches();
    
    //Metodo para obtener datos combinados
    public List <DuenioMascotaDTO> getDuenioMascota ();
}
