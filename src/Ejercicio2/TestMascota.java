public class TestMascota {
    public static void main(String[] args) {
        Mascota mascota1 = new Mascota("Luna", "Perro", 3);
        
        mascota1.mostrarInfo();
        
        mascota1.cumplirAnios();
        mascota1.mostrarInfo();
        
        mascota1.cumplirAnios();
        mascota1.mostrarInfo();
    }
}