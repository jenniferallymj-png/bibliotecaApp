// Código revisado para el parcial
package com.jennifer.bibliotecaApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.jennifer.bibliotecaApp.entity.Autor;
import com.jennifer.bibliotecaApp.repository.AutorRepository;

import java.util.Optional;

@Controller
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorRepository autorRepository;

    @GetMapping
    public String listarAutores(Model model) {
        model.addAttribute("autores", autorRepository.findAll());
        return "autores/lista"; //templates/autores/lista.html
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("autor", new Autor());
        return "autores/formulario"; //templates/autores/formulario.html
    }

    @PostMapping("/guardar")
    public String guardarAutor(@ModelAttribute("autor") Autor autor, RedirectAttributes flash) {
        autorRepository.save(autor);
        flash.addFlashAttribute("success", "¡Autor guardado con éxito en la base de datos!"); // FlashRedirect
        return "redirect:/autores";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Long id, Model model, RedirectAttributes flash) {
        Optional<Autor> autor = autorRepository.findById(id);
        if (autor.isPresent()) {
            model.addAttribute("autor", autor.get());
            return "autores/formulario";
        }
        flash.addFlashAttribute("error", "El autor solicitado no existe.");
        return "redirect:/autores";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarAutor(@PathVariable("id") Long id, RedirectAttributes flash) {
        try {
            autorRepository.deleteById(id);
            flash.addFlashAttribute("success", "¡Autor eliminado correctamente!");
        } catch (Exception e) {
            flash.addFlashAttribute("error", "No se puede eliminar el autor porque tiene libros asignados.");
        }
        return "redirect:/autores";
    }
}
