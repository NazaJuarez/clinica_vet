
package com.example.clinicaVeterinaria.service;

import com.example.clinicaVeterinaria.dto.DuenioMascotaDTO;
import com.example.clinicaVeterinaria.model.Mascota;
import com.example.clinicaVeterinaria.repository.IMascotaRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MascotaService implements IMascotaService{
    
    @Autowired
    private IMascotaRepository mascoRepository;

    @Override
    public void createMascota(Mascota mascota) {
        mascoRepository.save(mascota);
    }

    @Override
    public List<Mascota> readMascotas() {
        List <Mascota> listaMascotas=mascoRepository.findAll();
        return listaMascotas;
    }

    @Override
    public Mascota findMascota(Long id_mascota) {
        Mascota mascota=mascoRepository.findById(id_mascota).orElse(null);
        return mascota;
    }

    @Override
    public void editMascota(Mascota masco) {
        this.createMascota(masco);
    }

    @Override
    public void deleteMascota(Long id_mascota) {
        mascoRepository.deleteById(id_mascota);
    }

    @Override
    public List<Mascota> getCaniches() {
        
        List <Mascota> listaMascotas=this.readMascotas();
        List <Mascota> listaCaniches=new ArrayList<>();
        
        for(Mascota masco:listaMascotas){
            if(masco.getEspecie().equalsIgnoreCase("perro") && masco.getRaza().equalsIgnoreCase("caniche")){
                listaCaniches.add(masco);
            }
        }
        return listaCaniches;
    }

    @Override
    public List<DuenioMascotaDTO> getDuenioMascota() {
        
        List <Mascota> listaMascotas=this.readMascotas();
        List <DuenioMascotaDTO> listaDuenioMasco=new ArrayList<>();
        DuenioMascotaDTO duenioMasco = new DuenioMascotaDTO();
        
        for(Mascota masco:listaMascotas){
            
            System.out.println(masco.getNombre());
            
            duenioMasco.setNombre_duenio(masco.getDuenio().getNombre());
            duenioMasco.setApellido_duenio(masco.getDuenio().getApellido());
            duenioMasco.setNombre_mascota(masco.getNombre());
            duenioMasco.setEspecie(masco.getEspecie());
            duenioMasco.setRaza(masco.getRaza());
            
            listaDuenioMasco.add(duenioMasco);
            
            duenioMasco=new DuenioMascotaDTO();//reseteo
            
        }
        
        return listaDuenioMasco;
    }
    
}
