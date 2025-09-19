public class TestNaveEspacial {
    public static void main(String[] args) {
        NaveEspacial nave = new NaveEspacial("Enterprise", 50);
        
        nave.mostrarEstado();
        
        nave.despegar();
        nave.mostrarEstado();
        
        nave.avanzar(100);
        
        nave.avanzar(60);
        nave.mostrarEstado();
        
        nave.recargarCombustible(70);
        nave.mostrarEstado();
        
        nave.avanzar(100);
        nave.mostrarEstado();
    }
}