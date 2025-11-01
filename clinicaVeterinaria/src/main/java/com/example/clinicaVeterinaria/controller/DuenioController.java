package com.example.clinicaVeterinaria.controller;

import com.example.clinicaVeterinaria.model.Duenio;
import com.example.clinicaVeterinaria.service.IDuenioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DuenioController {

    @Autowired
    private IDuenioService duenioServ;

    //Endpoint para crear duenio
    @PostMapping("/duenio/crear")
    public String createDuenio(@RequestBody Duenio duenio) {
        duenioServ.createDuenio(duenio);

        return "La mascota se ha creado correctamente ";
    }

    //Endpoint para obtener todos los duenios
    @GetMapping("/duenio/traer")
    public List<Duenio> getDuenios() {

        return duenioServ.readDuenios();

    }

    //Endpoint para editar los duenios
    @PostMapping("/duenio/editar/")
    public String editDuenio(@RequestBody Duenio duenio) {

        duenioServ.editDuenio(duenio);
        return "Duenio editado correctamente";
    }

    //Endpoint para eliminar los duenios
    @PostMapping("/duenio/eliminar/{id_duenio}")
    public String editMascota(@PathVariable Long id_duenio) {

        duenioServ.deleteDuenio(id_duenio);
        return "El duenio fue eliminada correctamente";
    }

}
