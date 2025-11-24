package Reservas;

public class Sala extends Recurso {
    private int capacidad;

    public Sala(String nombre, String ubicacion, int capacidad){
        super(nombre, ubicacion);
        this.capacidad = capacidad;
    }

    public int getCapacidad(){
        return capacidad;
    }
    public void setCapacidad(int capacidad){
        this.capacidad = capacidad;
    }
      public void mostrarCapacidad() {
        System.out.println("Capacidad: " + capacidad);
    }
      @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Capacidad: " + capacidad);
    }
    
}
