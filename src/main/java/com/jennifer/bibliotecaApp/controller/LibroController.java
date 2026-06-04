package com.jennifer.bibliotecaApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.jennifer.bibliotecaApp.entity.Libro;
import com.jennifer.bibliotecaApp.repository.LibroRepository;
import com.jennifer.bibliotecaApp.repository.AutorRepository;

import java.util.Optional;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    @GetMapping
    public String listarLibros(Model model) {
        model.addAttribute("libros", libroRepository.findAll());
        return "libros/lista"; //templates/libros/lista.html
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("autores", autorRepository.findAll());
        return "libros/formulario";
    }

    @PostMapping("/guardar")
    public String guardarLibro(@ModelAttribute("libro") Libro libro, RedirectAttributes flash) {
        libroRepository.save(libro);
        flash.addFlashAttribute("success", "¡Libro registrado exitosamente!");
        return "redirect:/libros";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model, RedirectAttributes flash) {
        Optional<Libro> libro = libroRepository.findById(id);
        if (libro.isPresent()) {
            model.addAttribute("libro", libro.get());
            model.addAttribute("autores", autorRepository.findAll());
            return "libros/formulario";
        }
        flash.addFlashAttribute("error", "El libro no existe.");
        return "redirect:/libros";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable("id") Long id, RedirectAttributes flash) {
        libroRepository.deleteById(id);
        flash.addFlashAttribute("success", "El libro ha sido removido del catálogo.");
        return "redirect:/libros";
    }
}
