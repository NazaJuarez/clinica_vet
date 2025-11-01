package com.example.clinicaVeterinaria.controller;

import com.example.clinicaVeterinaria.dto.DuenioMascotaDTO;
import com.example.clinicaVeterinaria.model.Mascota;
import com.example.clinicaVeterinaria.service.IMascotaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MascotaController {

    @Autowired
    private IMascotaService mascoServ;

    //Endpoint para crear mascota
    @PostMapping("/mascota/crear")
    public String createMascota(@RequestBody Mascota mascota) {
        mascoServ.createMascota(mascota);

        return "La mascota se ha creado correctamente ";
    }

    //Endpoint para obtener todas las mascotas
    @GetMapping("/mascotas/traer")
    public List<Mascota> getMascotas() {

        return mascoServ.readMascotas();

    }

    //Endpoint para editar las mascotas
    @PutMapping("/mascota/editar")
    public String editMascota(@RequestBody Mascota id_mascota) {

        mascoServ.editMascota(id_mascota);
        return "Mascota editada correctamente";
    }

    //Endpoint para eliminar las mascotas
    @PostMapping("/mascota/eliminar/{id_mascota}")
    public String editMascota(@PathVariable Long id_mascota) {

        mascoServ.deleteMascota(id_mascota);
        return "La mascota fue eliminada correctamente";
    }

    //Endpoint para obtener caniches
    @GetMapping ("/mascotas/traerCaniches")
    public List <Mascota> gerCaniches(){
        
        return mascoServ.getCaniches();
    }
    
    //Endpoint para obtener lista de mascota + duenio 
    @GetMapping ("/mascotass/traer-duenios")
    public List <DuenioMascotaDTO> getMascotaDuenio(){
        
        return mascoServ.getDuenioMascota();
    }
    
}
