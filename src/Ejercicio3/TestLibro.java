public class TestLibro {
    public static void main(String[] args) {
        Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes", 1605);
        
        libro1.mostrarInfo();
        
        libro1.setAnoPublicacion(2030);
        
        libro1.setAnoPublicacion(2020);
        
        libro1.mostrarInfo();
    }
}