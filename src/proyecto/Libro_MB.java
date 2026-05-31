/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

/**
 *
 * @author Det-Pc
 */
public class Libro_MB extends MaterialBiblioteca implements IPrestamo {
    
    //atributos
    private String genero;
    private int numeroPaginas;

    //constructores
    public Libro_MB() {
    }
    
    
    public Libro_MB(String codigo, String titulo, String autor, int anioPublicacion, String genero, int numeroPaginas) {
        super(codigo, titulo, autor, anioPublicacion);
        this.genero = genero;
        this.numeroPaginas = numeroPaginas;
    }

    //getters y setters
    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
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
        System.out.println("---Datos del libro----");
        super.mostrarInformacion(); 
        System.out.println("Genero: " + genero);
        System.out.println("Numero de paginas: " + numeroPaginas);
          
    }

    
    @Override
    public double calcularMulta(int diasRetraso) {
        double multa = 0;
        
        if (diasRetraso < 0) {
            System.out.println("Los dias de retraso no pueden ser negativos.");
        } else {
            multa = diasRetraso * 0.50;
        }
        
        return multa;
    }

    @Override
    public void Prestar() {
        if (disponible.equals("No disponible")) {
            System.out.println("El libro no esta disponible.");
        } else {
            disponible = "No disponible";
        }
    }

    @Override
    public void Devolver() {
        disponible = "Disponible";
    }
}
