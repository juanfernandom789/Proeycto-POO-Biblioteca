/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto;

import java.util.Scanner;

/**
 *
 * @author Det-Pc
 */
public class Proyecto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcion = 0;

        do {
            System.out.println("===== Sistema de Biblioteca =====");
            System.out.println("1. Agregar usuario");
            System.out.println("2. Agregar material");
            System.out.println("3. Mostrar usuarios");
            System.out.println("4. Mostrar materiales");
            System.out.println("5. Prestar material");
            System.out.println("6. Devolver material");
            System.out.println("7. Mostrar prestamos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {
                    case 1:
                        System.out.println("1. Estudiante");
                        System.out.println("2. Docente");
                        System.out.print("Tipo de usuario: ");
                        int tipoUsuario = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Ingrese el ID: ");
                        String id = sc.nextLine();
                        System.out.print("Ingrese la cedula: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese los nombres: ");
                        String nombres = sc.nextLine();
                        System.out.print("Ingrese la edad: ");
                        int edad = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Ingrese la direccion: ");
                        String direccion = sc.nextLine();

                        if (tipoUsuario == 1) {
                            Estudiante_Usu estudiante = new Estudiante_Usu();

                            System.out.print("Ingrese la carrera: ");
                            String carrera = sc.nextLine();
                            System.out.print("Ingrese el semestre: ");
                            String semestre = sc.nextLine();

                            estudiante.setId(id);
                            estudiante.setCedula(cedula);
                            estudiante.setNombres(nombres);
                            estudiante.setEdad(edad);
                            estudiante.setDireccionDomicilio(direccion);
                            estudiante.setCarrera(carrera);
                            estudiante.setSemestre(semestre);

                            biblioteca.agregarUsuario(estudiante);
                            System.out.println("Estudiante agregado correctamente.");

                        } else if (tipoUsuario == 2) {
                            Docente_Usu docente = new Docente_Usu();

                            System.out.print("Ingrese el departamento: ");
                            String departamento = sc.nextLine();
                            System.out.print("Ingrese la especialidad: ");
                            String especialidad = sc.nextLine();

                            docente.setId(id);
                            docente.setCedula(cedula);
                            docente.setNombres(nombres);
                            docente.setEdad(edad);
                            docente.setDireccionDomicilio(direccion);
                            docente.setDepartamento(departamento);
                            docente.setEspecialidad(especialidad);

                            biblioteca.agregarUsuario(docente);
                            System.out.println("Docente agregado correctamente.");

                        } else {
                            System.out.println("Tipo de usuario no valido.");
                        }
                        break;

                    case 2:
                        System.out.println("1. Libro");
                        System.out.println("2. Revista");
                        System.out.println("3. Tesis");
                        System.out.print("Tipo de material: ");
                        int tipoMaterial = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Ingrese el codigo: ");
                        String codigo = sc.nextLine();
                        System.out.print("Ingrese el titulo: ");
                        String titulo = sc.nextLine();
                        System.out.print("Ingrese el autor: ");
                        String autor = sc.nextLine();
                        System.out.print("Ingrese el anio de publicacion: ");
                        int anio = sc.nextInt();
                        sc.nextLine();

                        if (tipoMaterial == 1) {
                            Libro_MB libro = new Libro_MB();

                            System.out.print("Ingrese el genero: ");
                            String genero = sc.nextLine();
                            System.out.print("Ingrese el numero de paginas: ");
                            int numeroPaginas = sc.nextInt();
                            sc.nextLine();

                            libro.setCodigo(codigo);
                            libro.setTitulo(titulo);
                            libro.setAutor(autor);
                            libro.setAnioPublicacion(anio);
                            libro.setGenero(genero);
                            libro.setNumeroPaginas(numeroPaginas);

                            biblioteca.agregarMaterial(libro);
                            System.out.println("Libro agregado correctamente.");

                        } else if (tipoMaterial == 2) {
                            Revista_MB revista = new Revista_MB();

                            System.out.print("Ingrese el numero de edicion: ");
                            int numeroEdicion = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Ingrese la categoria: ");
                            String categoria = sc.nextLine();

                            revista.setCodigo(codigo);
                            revista.setTitulo(titulo);
                            revista.setAutor(autor);
                            revista.setAnioPublicacion(anio);
                            revista.setNumeroEdicion(numeroEdicion);
                            revista.setCategoria(categoria);

                            biblioteca.agregarMaterial(revista);
                            System.out.println("Revista agregada correctamente.");

                        } else if (tipoMaterial == 3) {
                            Tesis_MB tesis = new Tesis_MB();

                            System.out.print("Ingrese el tema: ");
                            String tema = sc.nextLine();
                            System.out.print("Ingrese el departamento: ");
                            String departamentoTesis = sc.nextLine();

                            tesis.setCodigo(codigo);
                            tesis.setTitulo(titulo);
                            tesis.setAutor(autor);
                            tesis.setAnioPublicacion(anio);
                            tesis.setTema(tema);
                            tesis.setDepartamento(departamentoTesis);

                            biblioteca.agregarMaterial(tesis);
                            System.out.println("Tesis agregada correctamente.");

                        } else {
                            System.out.println("Tipo de material no valido.");
                        }
                        break;

                    case 3:
                        biblioteca.mostrarUsuarios();
                        break;

                    case 4:
                        biblioteca.mostrarMateriales();
                        break;

                    case 5:
                        System.out.print("Ingrese el ID del usuario: ");
                        String idUsuario = sc.nextLine();
                        System.out.print("Ingrese el codigo del material: ");
                        String codigoMaterial = sc.nextLine();

                        Usuario usuario = biblioteca.buscarUsuarioPorId(idUsuario);
                        MaterialBiblioteca material = biblioteca.buscarMaterialPorCodigo(codigoMaterial);

                        if (usuario != null) {
                            if (material != null) {
                            System.out.print("Ingrese la fecha de prestamo: ");
                            String fechaPrestamo = sc.nextLine();
                            System.out.print("Ingrese la fecha de devolucion: ");
                            String fechaDevolucion = sc.nextLine();
                            
                            Prestamo prestamo = biblioteca.prestarMaterial(usuario, material, fechaPrestamo, fechaDevolucion);
                            if (prestamo != null) {
                                System.out.println("Prestamo registrado correctamente.");
                            }
                            } else {
                                System.out.println("Material no encontrado.");
                            }
                        } else {
                            System.out.println("Usuario no encontrado.");
                        }
                        break;

                    case 6:
                        System.out.print("Ingrese el codigo del material: ");
                        String codigoDevolver = sc.nextLine();
                        System.out.print("Ingrese dias de retraso: ");
                        int diasRetraso = sc.nextInt();
                        sc.nextLine();

                        if (biblioteca.devolverMaterial(codigoDevolver, diasRetraso)) {
                            System.out.println("Devolucion registrada correctamente.");
                        }
                        break;

                    case 7:
                        biblioteca.mostrarPrestamos();
                        break;

                    case 0:
                        System.out.println("Programa finalizado.");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }
            } catch (Exception e) {
                System.out.println("Error al ingresar datos.");
                sc.nextLine();
            }
        } while (opcion != 0);
    }
    
}
