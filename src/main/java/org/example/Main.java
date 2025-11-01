package org.example;
import org.example.CasoPractico1.Alumno;
import org.example.CasoPractico2.Producto;
import org.example.CasoPractico3.Libro;
import org.example.CasoPractico4.Empleado;

import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Alumno> alumnos = Arrays.asList(
                new Alumno("Ana Garcia", 8.5, "A"),
                new Alumno("Luis Perez", 6.0, "B"),
                new Alumno("Carla Diaz", 9.2, "A"),
                new Alumno("Pedro Lopez", 7.0, "B"),
                new Alumno("Elena Ruiz", 5.5, "C")
        );
        List<Producto> productos = Arrays.asList(
                new Producto("Portátil", "Electrónica", 750.0, 10),
                new Producto("Camiseta", "Ropa", 20.0, 50),
                new Producto("Teléfono móvil", "Electrónica", 500.0, 15),
                new Producto("Zapatos", "Calzado", 80.0, 30),
                new Producto("Auriculares", "Electrónica", 100.0, 25)
        );
        List<Libro> libros = Arrays.asList(
                new Libro("Cien Años de Soledad", "Gabriel García Márquez", 417, 20),
                new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 863, 25),
                new Libro("La Sombra del Viento", "Carlos Ruiz Zafón", 576, 15),
                new Libro("El Amor en los Tiempos del Cólera", "Gabriel García Márquez", 348, 18),
                new Libro("1984", "George Orwell", 328, 22)
        );
        List<Empleado> empleados = Arrays.asList(
                new Empleado("María Fernández", "Ventas", 3000.0, 28),
                new Empleado("Javier Gómez", "Marketing", 3500.0, 35),
                new Empleado("Laura Sánchez", "Desarrollo", 4000.0, 30),
                new Empleado("Carlos Rodríguez", "Recursos Humanos", 3200.0, 40),
                new Empleado("Ana Martínez", "Finanzas", 4500.0, 45)
        );

        // Caso Práctico 1
        //1. Obtener los nombres de los alumnos aprobados (nota ≥ 7) en mayúsculas y ordenados.
        List<String> nombresAprobadosOrdenados = alumnos.stream()
                .filter(a -> a.getNota() >= 7.0)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        System.out.println("1. Aprobados: " + nombresAprobadosOrdenados);

        // 2. Calcular el promedio general de notas.
        double promedioGeneral = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0.0);
        System.out.println("2. Promedio general: " + promedioGeneral);

        // 3. Agrupar alumnos por curso usando Collectors.groupingBy().
        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        System.out.println("3. Alumnos agrupados por curso: " + alumnosPorCurso);

        // 4. Obtener los 3 mejores promedios.
        List<Alumno> top3Alumnos = alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("4. Top 3 mejores promedios: " + top3Alumnos);

        // Caso Práctico 2
        // 1. Listar los productos con precio mayor a 100, ordenados por precio descendente.
        List<Producto> productosCarosOrdenados = productos.stream()
                .filter(p -> p.getPrecio() > 100.0)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .collect(Collectors.toList());
        System.out.println("\n1. Productos > 100 (descendente): " + productosCarosOrdenados);

        // 2. Agrupar productos por categoría y calcular el stock total.
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));
        System.out.println("2. Stock total por categoría: " + stockPorCategoria);

        // 3. Generar un String separando con ";" cada producto que contenga nombre y precio, usando map + collect(joining).
        String productosString = productos.stream()
                .map(p -> p.getNombre() + " (" + p.getPrecio() + "€)")
                .collect(Collectors.joining("; "));
        System.out.println("3. String de productos: " + productosString);

        // 4. Calcular el precio promedio general y por categoría.
        // Precio Promedio General
        double precioPromedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);
        System.out.println("4a. Precio promedio general: " + precioPromedioGeneral);

        // Precio Promedio por Categoría
        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
        System.out.println("4b. Precio promedio por categoría: " + promedioPorCategoria);

        // Caso Práctico 3
        // 1. Listar los títulos de los libros con más de 300 páginas, ordenados alfabéticamente.
        List<String> titulosLargosOrdenados = libros.stream()
                .filter(l -> l.getPagina() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("\n1. Títulos > 300 páginas (ordenados): " + titulosLargosOrdenados);

        // 2. Calcular el promedio de páginas de todos los libros.
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPagina)
                .average()
                .orElse(0.0);
        System.out.println("2. Promedio de páginas: " + promedioPaginas);

        // 3. Agrupar los libros por autor y contar cuántos libros tiene cada uno.
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
        System.out.println("3. Libros contados por autor: " + librosPorAutor);

        // 4. Obtener el libro más caro de la lista.
        Optional<Libro> libroMasCaro = libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio));
        System.out.println("4. Libro más caro: " + libroMasCaro.orElse(null));

        // Caso Práctico 4
        // 1. Obtener la lista de empleados cuyo salario sea mayor a 2000, ordenados por salario descendente.
        List<Empleado> empleadosAltoSalario = empleados.stream()
                .filter(e -> e.getSalario() > 2000.0)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .collect(Collectors.toList());
        System.out.println("\n1. Empleados > 2000€ (descendente): " + empleadosAltoSalario);

        // 2. Calcular el salario promedio general.
        double salarioPromedioGeneral = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0.0);
        System.out.println("2. Salario promedio general: " + salarioPromedioGeneral);

        // 3. Agrupar los empleados por departamento y calcular la suma de salarios de cada uno.
        Map<String, Double> sumaSalariosPorDepartamento = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));
        System.out.println("3. Suma de salarios por departamento: " + sumaSalariosPorDepartamento);

        // 4. Obtener los nombres de los 2 empleados más jóvenes.
        List<String> nombresMasJovenes = empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .collect(Collectors.toList());
        System.out.println("4. Nombres de los 2 más jóvenes: " + nombresMasJovenes);
    }
}