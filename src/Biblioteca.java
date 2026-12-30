 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author macho
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Biblioteca {

    private List<Libro> libros = new ArrayList<>();

    public void agregarLibro(Libro libro) {
        if (libro == null) {
            throw new IllegalArgumentException("El libro no puede ser null");
        }

        libros.add(libro);
    }

    public List<Libro> getLibros() {
        return Collections.unmodifiableList(libros);
    }

    public void mostrarDisponibles() {
        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                libro.mostrarInformacion();
                System.out.println("----------------");
            }
        }
    }

    public int contarLibros() {
        return libros.size();
    }
}

