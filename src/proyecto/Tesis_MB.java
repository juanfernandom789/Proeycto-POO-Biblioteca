/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author Det-Pc
 */
public class Tesis_MB extends MaterialBiblioteca{
    
    //atributos
    private String tema;
    private String departamento;

    //constructores
    public Tesis_MB() {
    }

    public Tesis_MB(String codigo, String titulo, String autor, int anioPublicacion, String tema, String departamento) {
        super(codigo, titulo, autor, anioPublicacion);
        this.tema = tema;
        this.departamento = departamento;
    }

    //getters y setters
    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getDisponible() {
        return disponible;
    }

    public void setDisponible(String disponible) {
        this.disponible = disponible;
    }

    //metodos
    @Override
    public void mostrarInformacion() {
        System.out.println("----Datos de Tesis----");
        super.mostrarInformacion(); 
        System.out.println("Tema: " + tema);
        System.out.println("Departamento: " + departamento);
    }
    

    @Override
    public double calcularMulta(int diasRetraso) {
        double multa = 0;
        
        if (diasRetraso < 0) {
            System.out.println("Los dias de retraso no pueden ser negativos.");
        } else {
            multa = diasRetraso * 1.5;
        }
        
        return multa;
    }
}
