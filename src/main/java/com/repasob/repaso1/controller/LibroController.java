package com.repasob.repaso1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.repasob.repaso1.dto.LibroDTO;
import com.repasob.repaso1.service.LibroService;

@RestController
@RequestMapping("/libros")
public class LibroController {
    @Autowired
    private LibroService libroService;

     @GetMapping
    public List<LibroDTO> getAllLibros() {
        return libroService.findAll();
    }

     @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LibroDTO createLibro(@RequestBody LibroDTO libroDTO) {
        return libroService.save(libroDTO);
    }

     @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLibro(@PathVariable Integer id) {
        libroService.eliminarLibro(id);
    }

    @PutMapping("anular/{id}")
    public LibroDTO anularLibro(@PathVariable Integer id) {
        return libroService.anularLibro(id);
    }

    @PutMapping("modificar/{id}")
    public LibroDTO modificarLibro(@PathVariable Integer id, @RequestBody LibroDTO libroDTO) {
        return libroService.modificarLibro(id, libroDTO);
    }
}
