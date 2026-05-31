/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author Det-Pc
 */
public class Revista_MB extends MaterialBiblioteca implements IPrestamo {
    
    //atributos
    private String categoria;
    private int numeroEdicion;

    //constructores
    public Revista_MB() {
    }

    public Revista_MB(String codigo, String titulo, String autor, int anioPublicacion, int numeroEdicion, String categoria) {
        super(codigo, titulo, autor, anioPublicacion);
        this.categoria = categoria;
        setNumeroEdicion(numeroEdicion);
    }

    //getters y setters
    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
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
        System.out.println("----Datos de Revista----");
        super.mostrarInformacion(); 
        System.out.println("Categoria: " + categoria);
        System.out.println("Numero de Edicion: " + numeroEdicion);
        
        
    } 
    
    @Override
    public double calcularMulta(int diasRetraso) {
        double multa = 0;
        
        if (diasRetraso < 0) {
            System.out.println("Los dias de retraso no pueden ser negativos.");
        } else {
            multa = diasRetraso * 1.0;
        }
        
        return multa;
    }

    @Override
    public void Prestar() {
        if (disponible.equals("No disponible")) {
            System.out.println("La revista no esta disponible.");
        } else {
            disponible = "No disponible";
        }
    }

    @Override
    public void Devolver() {
        disponible = "Disponible";
    }
}
