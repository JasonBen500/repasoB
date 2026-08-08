/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.repasob.repaso1.entity;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 *
 * @author benny
 */
@Entity
@Table(name = "libro")
@NamedQueries({
    @NamedQuery(name = "Libro.findAll", query = "SELECT l FROM Libro l")})
public class Libro implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ID_LIBRO_10")
    private Integer idLibro10;
    @Column(name = "ESTADO_10")
    private Boolean estado10;
    @Basic(optional = false)
    @Column(name = "TITULO_10")
    private String titulo10;
    @Basic(optional = false)
    @Column(name = "AUTOR_10")
    private String autor10;
    @Basic(optional = false)
    @Column(name = "ISBN_10")
    private String isbn10;
    @Basic(optional = false)
    @Column(name = "EDITORIAL_10")
    private String editorial10;

    public Libro() {
    }

    public Libro(Integer idLibro10) {
        this.idLibro10 = idLibro10;
    }

    public Libro(Integer idLibro10, String titulo10, String autor10, String isbn10, String editorial10) {
        this.idLibro10 = idLibro10;
        this.titulo10 = titulo10;
        this.autor10 = autor10;
        this.isbn10 = isbn10;
        this.editorial10 = editorial10;
    }

    public Integer getIdLibro10() {
        return idLibro10;
    }

    public void setIdLibro10(Integer idLibro10) {
        this.idLibro10 = idLibro10;
    }

    public Boolean getEstado10() {
        return estado10;
    }

    public void setEstado10(Boolean estado10) {
        this.estado10 = estado10;
    }

    public String getTitulo10() {
        return titulo10;
    }

    public void setTitulo10(String titulo10) {
        this.titulo10 = titulo10;
    }

    public String getAutor10() {
        return autor10;
    }

    public void setAutor10(String autor10) {
        this.autor10 = autor10;
    }

    public String getIsbn10() {
        return isbn10;
    }

    public void setIsbn10(String isbn10) {
        this.isbn10 = isbn10;
    }

    public String getEditorial10() {
        return editorial10;
    }

    public void setEditorial10(String editorial10) {
        this.editorial10 = editorial10;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLibro10 != null ? idLibro10.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Libro)) {
            return false;
        }
        Libro other = (Libro) object;
        if ((this.idLibro10 == null && other.idLibro10 != null) || (this.idLibro10 != null && !this.idLibro10.equals(other.idLibro10))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.repasob.repaso1.entity.Libro[ idLibro10=" + idLibro10 + " ]";
    }
    
}
