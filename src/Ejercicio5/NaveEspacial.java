public class NaveEspacial {
    private String nombre;
    private double combustible;
    private double combustibleMaximo = 100.0;
    
    public NaveEspacial(String nombre, double combustible) {
        this.nombre = nombre;
        if (combustible <= combustibleMaximo) {
            this.combustible = combustible;
        } else {
            this.combustible = combustibleMaximo;
        }
    }
    
    public void despegar() {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado");
        } else {
            System.out.println("No hay suficiente combustible para despegar");
        }
    }
    
    public void avanzar(double distancia) {
        double consumo = distancia * 0.5;
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println(nombre + " avanzo " + distancia + " km");
        } else {
            System.out.println("No hay suficiente combustible para avanzar " + distancia + " km");
        }
    }
    
    public void recargarCombustible(double cantidad) {
        combustible += cantidad;
        if (combustible > combustibleMaximo) {
            combustible = combustibleMaximo;
        }
        System.out.println("Combustible recargado. Actual: " + combustible);
    }
    
    public void mostrarEstado() {
        System.out.println("Nave: " + nombre);
        System.out.println("Combustible: " + combustible + "/" + combustibleMaximo);
    }
}