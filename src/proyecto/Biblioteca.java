/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

import java.util.ArrayList;

/**
 *
 * @author Det-Pc
 */
public class Biblioteca {
    //atributos
    private ArrayList<Usuario> listaUsuarios;
    private ArrayList<MaterialBiblioteca> listaMateriales;
    private ArrayList<Prestamo> listaPrestamos;

    //constructor
    public Biblioteca() {
        listaUsuarios = new ArrayList<>();
        listaMateriales = new ArrayList<>();
        listaPrestamos = new ArrayList<>();
    }

    //getters y setters
    public ArrayList<Usuario> getListaUsuarios() {
        return listaUsuarios;
    }

    public void setListaUsuarios(ArrayList<Usuario> listaUsuarios) {
        this.listaUsuarios = listaUsuarios;
    }

    public ArrayList<MaterialBiblioteca> getListaMateriales() {
        return listaMateriales;
    }

    public void setListaMateriales(ArrayList<MaterialBiblioteca> listaMateriales) {
        this.listaMateriales = listaMateriales;
    }

    public ArrayList<Prestamo> getListaPrestamos() {
        return listaPrestamos;
    }

    public void setListaPrestamos(ArrayList<Prestamo> listaPrestamos) {
        this.listaPrestamos = listaPrestamos;
    }

    //metodos
    public void agregarUsuario(Usuario usuario){
        if (usuario == null) {
            System.out.println("El usuario no puede ser nulo.");
        } else {
            listaUsuarios.add(usuario);
        }
    }

    public void agregarMaterial(MaterialBiblioteca material){
        if (material == null) {
            System.out.println("El material no puede ser nulo.");
        } else {
            listaMateriales.add(material);
        }
    }

    public Prestamo prestarMaterial(Usuario usuario, MaterialBiblioteca material, String fechaPrestamo, String fechaDevolucion) {
        Prestamo prestamo = null;
        
        if (buscarUsuarioPorId(usuario.getId()) == null) {
            System.out.println("El usuario no esta registrado.");
        } else if (buscarMaterialPorCodigo(material.getCodigo()) == null) {
            System.out.println("El material no esta registrado.");
        } else if (!(material instanceof IPrestamo)) {
            System.out.println("Este material no se puede prestar.");
        } else if (material.getDisponible().equals("No disponible")) {
            System.out.println("El material no esta disponible.");
        } else {
            ((IPrestamo) material).Prestar();
            prestamo = new Prestamo(usuario, material, fechaPrestamo, fechaDevolucion);
            listaPrestamos.add(prestamo);
        }

        return prestamo;
    }

    public boolean devolverMaterial(String codigoMaterial, int diasRetraso){
        boolean devuelto = false;
        Prestamo prestamo = buscarPrestamoPorCodigo(codigoMaterial);
        
        if (prestamo == null) {
            System.out.println("No existe un prestamo activo para ese material.");
        } else {
            MaterialBiblioteca material = prestamo.getMaterial();
            if (material instanceof IPrestamo) {
                ((IPrestamo) material).Devolver();
            }
            prestamo.calcularMulta(diasRetraso);
            devuelto = true;
        }
        
        return devuelto;
    }

    public void mostrarUsuarios(){
        for (int i = 0; i < listaUsuarios.size(); i++) {
            listaUsuarios.get(i).mostrarInformacion();
            System.out.println();
        }
    }

    public void mostrarMateriales(){
        for (int i = 0; i < listaMateriales.size(); i++) {
            listaMateriales.get(i).mostrarInformacion();
            System.out.println();
        }
    }

    public void mostrarPrestamos(){
        for (int i = 0; i < listaPrestamos.size(); i++) {
            listaPrestamos.get(i).mostrarInformacion();
            System.out.println();
        }
    }

    public MaterialBiblioteca buscarMaterialPorCodigo(String codigo) {
        MaterialBiblioteca materialEncontrado = null;
        
        for (int i = 0; i < listaMateriales.size(); i++) {
            if (listaMateriales.get(i).getCodigo().equals(codigo)) {
                materialEncontrado = listaMateriales.get(i);
            }
        }
        
        return materialEncontrado;
    }

    public Usuario buscarUsuarioPorId(String id) {
        Usuario usuarioEncontrado = null;
        
        for (int i = 0; i < listaUsuarios.size(); i++) {
            if (listaUsuarios.get(i).getId().equals(id)) {
                usuarioEncontrado = listaUsuarios.get(i);
            }
        }
        
        return usuarioEncontrado;
    }

    public Prestamo buscarPrestamoPorCodigo(String codigoMaterial) {
        Prestamo prestamoEncontrado = null;
        
        for (int i = 0; i < listaPrestamos.size(); i++) {
            MaterialBiblioteca material = listaPrestamos.get(i).getMaterial();
            if (material.getCodigo().equals(codigoMaterial)) {
                if (material.getDisponible().equals("No disponible")) {
                prestamoEncontrado = listaPrestamos.get(i);
                }
            }
        }
        
        return prestamoEncontrado;
    }
}
