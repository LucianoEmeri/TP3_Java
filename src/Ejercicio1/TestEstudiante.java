public class TestEstudiante {
    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Juan", "Perez", "Programacion II", 7.5);
        
        estudiante1.mostrarInfo();
        
        estudiante1.subirCalificacion(1.5);
        estudiante1.mostrarInfo();
        
        estudiante1.bajarCalificacion(0.8);
        estudiante1.mostrarInfo();
    }
}