public class TestGallina {
    public static void main(String[] args) {
        Gallina gallina1 = new Gallina(1, 0);
        Gallina gallina2 = new Gallina(2, 2);
        
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
        
        gallina1.envejecer();
        gallina1.ponerHuevo();
        gallina1.ponerHuevo();
        
        gallina2.ponerHuevo();
        gallina2.ponerHuevo();
        gallina2.envejecer();
        gallina2.ponerHuevo();
        
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
    }
}