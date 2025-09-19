public class Gallina {
    private int idGallina;
    private int edad;
    private int huevosPuestos;
    
    public Gallina(int idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0;
    }
    
    public void ponerHuevo() {
        if (edad >= 1) {
            this.huevosPuestos++;
            System.out.println("Gallina #" + idGallina + " puso un huevo! Total: " + huevosPuestos);
        } else {
            System.out.println("Gallina #" + idGallina + " es muy joven");
        }
    }
    
    public void envejecer() {
        this.edad++;
        System.out.println("Gallina #" + idGallina + " ahora tiene " + edad + " anios");
    }
    
    public void mostrarEstado() {
        System.out.println("Gallina #" + idGallina);
        System.out.println("Edad: " + edad + " anios");
        System.out.println("Huevos: " + huevosPuestos);
    }
}