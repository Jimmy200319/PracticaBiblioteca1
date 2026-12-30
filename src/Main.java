/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author macho
 */

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        // Crear tres libros
        Libro l1 = new Libro("Java", "Autor A");
        Libro l2 = new Libro("Python", "Autor B");
        Libro l3 = new Libro("C++", "Autor C");

        // Agregar los libros
        biblioteca.agregarLibro(l1);
        biblioteca.agregarLibro(l2);
        biblioteca.agregarLibro(l3);

        System.out.println("Total de libros: "
                + biblioteca.contarLibros());

        // Prestar un libro
        l1.prestar();

        System.out.println("\nLibros disponibles:");
        biblioteca.mostrarDisponibles();

        // Intentar agregar null
        try {
            biblioteca.agregarLibro(null);
        } catch (IllegalArgumentException e) {
            System.out.println("\nError: " + e.getMessage());
        }

        System.out.println("Total después de null: "
                + biblioteca.contarLibros());

        // Intentar modificar la lista
        try {
            biblioteca.getLibros().add(
                    new Libro("Nuevo libro", "Autor D"));
        } catch (UnsupportedOperationException e) {
            System.out.println(
                    "No se puede modificar la lista desde fuera.");
        }

        System.out.println("Total final: "
                + biblioteca.contarLibros());
    }
}

