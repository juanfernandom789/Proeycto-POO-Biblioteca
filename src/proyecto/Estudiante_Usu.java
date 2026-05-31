/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author Det-Pc
 */
public class Estudiante_Usu extends Usuario{
    //atributos
    private String carrera;
    private String semestre;

    //constructores
    public Estudiante_Usu() {
    }

    public Estudiante_Usu(String id, String cedula, String nombres, int edad, String direccionDomicilio, String carrera, String semestre) {
        super(id, cedula, nombres, edad, direccionDomicilio);
        this.carrera = carrera;
        this.semestre = semestre;
    }

    //getters y setters
    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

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
    @Override
    public void mostrarInformacion() {
        System.out.println("---Datos del estudiante---");
        super.mostrarInformacion();
        System.out.println("Carrera: " + carrera);
        System.out.println("Semestre: " + semestre);
    }
}
