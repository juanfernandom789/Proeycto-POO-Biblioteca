/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author Det-Pc
 */
public abstract class Usuario {
    //atributos
    protected String id, cedula, nombres, direccionDomicilio;
    protected int edad;

    //constructores
    public Usuario() {
    }

    public Usuario(String id, String cedula, String nombres, int edad, String direccionDomicilio) {
        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;
        this.edad = edad;
        this.direccionDomicilio = direccionDomicilio;
    }

    //getters y setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccionDomicilio() {
        return direccionDomicilio;
    }

    public void setDireccionDomicilio(String direccionDomicilio) {
        this.direccionDomicilio = direccionDomicilio;
    }

    //metodos
    public void consultarMateriales(Biblioteca biblioteca) {
        biblioteca.mostrarMateriales();
    }

    public Prestamo solicitarPrestamo(Biblioteca biblioteca, MaterialBiblioteca material) {
        return biblioteca.prestarMaterial(this, material, "", "");
    }

    public void mostrarInformacion() {
        System.out.println("ID: " + id);
        System.out.println("Cedula: " + cedula);
        System.out.println("Nombres: " + nombres);
        System.out.println("Edad: " + edad);
        System.out.println("Direccion: " + direccionDomicilio);
    }
}
