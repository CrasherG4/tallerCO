package com.desarrollo.taller.controller;

import com.desarrollo.taller.model.Reseña;
import com.desarrollo.taller.model.Usuario;
import com.desarrollo.taller.model.Pelicula;
import com.desarrollo.taller.repository.ReseñaRepository;
import com.desarrollo.taller.repository.PeliculaRepository;
import com.desarrollo.taller.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/resenas")
public class ReseñaController {

    @Autowired
    private ReseñaRepository reseñaRepository;

    @Autowired
    private PeliculaRepository peliculaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/pelicula/{idPelicula}")
    public String listarReseñas(@PathVariable Long idPelicula, Model model) {
        Pelicula pelicula = peliculaRepository.findById(idPelicula)
                .orElseThrow(() -> new RuntimeException("Película no encontrada"));
        model.addAttribute("pelicula", pelicula);
        model.addAttribute("reseñas", reseñaRepository.findAll()
                .stream().filter(r -> r.getPelicula().getId().equals(idPelicula)).toList());
        return "resenas/lista"; // template carpeta resenas/
    }

    @GetMapping("/nueva/{idPelicula}")
    public String nuevaReseña(@PathVariable Long idPelicula, Model model) {
        Pelicula pelicula = peliculaRepository.findById(idPelicula)
                .orElseThrow(() -> new RuntimeException("Película no encontrada"));
        Reseña reseña = new Reseña();
        reseña.setPelicula(pelicula);
        model.addAttribute("reseña", reseña);
        return "resenas/form"; // template carpeta resenas/
    }

    @PostMapping
    public String guardarReseña(Reseña reseña, Authentication auth) {
        Usuario usuario = usuarioRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        reseña.setUsuario(usuario);
        reseñaRepository.save(reseña);
        return "redirect:/resenas/pelicula/" + reseña.getPelicula().getId();
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarReseña(@PathVariable Long id) {
        Reseña reseña = reseñaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reseña no encontrada"));
        Long idPelicula = reseña.getPelicula().getId();
        reseñaRepository.deleteById(id);
        return "redirect:/resenas/pelicula/" + idPelicula;
    }

    @GetMapping
    public String listarTodas(Model model) {
        model.addAttribute("reseñas", reseñaRepository.findAll());
        return "resenas/lista"; // template general
    }
}
