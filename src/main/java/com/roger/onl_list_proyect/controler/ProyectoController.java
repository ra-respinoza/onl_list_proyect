package com.roger.onl_list_proyect.controler;

import com.roger.onl_list_proyect.model.Proyecto;
import com.roger.onl_list_proyect.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/proyectos")
@CrossOrigin(origins = "*") // Para que tu frontend pueda conectar sin problemas
public class ProyectoController {

    @Autowired
    private ProyectoService proyectoService;

    @GetMapping("/{id}")
    public ResponseEntity<Proyecto> getProyectoById(@PathVariable Long id) {
        Proyecto proyecto = proyectoService.obtenerDetalleProyecto(id);
        return ResponseEntity.ok(proyecto);
    }
}