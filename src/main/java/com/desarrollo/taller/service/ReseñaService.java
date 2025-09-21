package com.desarrollo.taller.service;

import com.desarrollo.taller.model.Reseña;
import com.desarrollo.taller.repository.ReseñaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReseñaService {

    @Autowired
    private ReseñaRepository reseñaRepository;

    public List<Reseña> listarReseñas() {
        return reseñaRepository.findAll();
    }

    public Reseña guardarReseña(Reseña reseña) {
        return reseñaRepository.save(reseña);
    }

    public Optional<Reseña> buscarPorId(Long id) {
        return reseñaRepository.findById(id);
    }

    public void eliminarReseña(Long id) {
        reseñaRepository.deleteById(id);
    }
}
