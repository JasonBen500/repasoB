package com.repasob.repaso1.service;

import com.repasob.repaso1.dto.LibroDTO;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.repasob.repaso1.entity.Libro;
import com.repasob.repaso1.repository.LibroRepository;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<LibroDTO> findAll() {
        return libroRepository.findAll()
        .stream()
        .map(this::convertToDTO)
        .collect(Collectors.toList());
    }

    public LibroDTO save(LibroDTO dto){
        Libro libro = convertToEntity(dto);
        Libro guardada = libroRepository.save(libro);
        return convertToDTO(guardada);
    }

    public void eliminarLibro(Integer idLibro_10) {
        if (!libroRepository.existsById(idLibro_10)) {
            throw new RuntimeException("El id del libro no existe " + idLibro_10);
        }
        libroRepository.deleteById(idLibro_10);
    }

    public LibroDTO anularLibro(Integer idLibro_10) {
        Libro libro = libroRepository.findById(idLibro_10)
                .orElseThrow(() -> new RuntimeException("El id del libro no existe " + idLibro_10));
        LibroDTO libroDTO = new LibroDTO();
        libroDTO.setEstado_10(false);
        libro.setEstado10(libroDTO.getEstado_10());

        Libro savedLibro = libroRepository.save(libro);
        return convertToDTO(savedLibro);
    }

    public LibroDTO modificarLibro(Integer idLibro_10, LibroDTO libroDTO) {
        Libro libro = libroRepository.findById(idLibro_10)
                .orElseThrow(() -> new RuntimeException("El id del libro no existe " + idLibro_10));

        libro.setTitulo10(libroDTO.getTitulo_10());
        libro.setAutor10(libroDTO.getAutor_10());
        libro.setIsbn10(libroDTO.getIsbn_10());
        libro.setEditorial10(libroDTO.getEditorial_10());

        Libro savedLibro = libroRepository.save(libro);
        return convertToDTO(savedLibro);
    }

    private LibroDTO convertToDTO(Libro c) {
        LibroDTO dto = new LibroDTO();
        dto.setIdLibro_10(c.getIdLibro10());
        dto.setEstado_10(c.getEstado10());
        dto.setTitulo_10(c.getTitulo10());
        dto.setAutor_10(c.getAutor10());
        dto.setIsbn_10(c.getIsbn10());
        dto.setEditorial_10(c.getEditorial10());
        return dto;
    }

    private Libro convertToEntity(LibroDTO dto) {
        Libro libro = new Libro();
        libro.setEstado10(dto.getEstado_10());
        libro.setTitulo10(dto.getTitulo_10());
        libro.setAutor10(dto.getAutor_10());
        libro.setIsbn10(dto.getIsbn_10());
        libro.setEditorial10(dto.getEditorial_10());
        return libro;
    }


}
