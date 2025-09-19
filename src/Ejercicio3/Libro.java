public class Libro {
    private String titulo;
    private String autor;
    private int anoPublicacion;
    
    public Libro(String titulo, String autor, int anoPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAnoPublicacion(anoPublicacion);
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public int getAnoPublicacion() {
        return anoPublicacion;
    }
    
    public void setAnoPublicacion(int anoPublicacion) {
        if (anoPublicacion > 0 && anoPublicacion <= 2024) {
            this.anoPublicacion = anoPublicacion;
            System.out.println("Anio actualizado: " + anoPublicacion);
        } else {
            System.out.println("Anio invalido");
        }
    }
    
    public void mostrarInfo() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Anio: " + anoPublicacion);
    }
}