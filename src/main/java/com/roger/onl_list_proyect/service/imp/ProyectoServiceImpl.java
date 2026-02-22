package com.roger.onl_list_proyect.service.imp;

import com.roger.onl_list_proyect.model.Proyecto;
import com.roger.onl_list_proyect.repository.ProyectoRepository;
import com.roger.onl_list_proyect.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProyectoServiceImpl implements ProyectoService {
    @Autowired
    private ProyectoRepository proyectoRepository;

    @Override
    public Proyecto obtenerDetalleProyecto(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));
    }
}