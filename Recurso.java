package Reservas;

public class Recurso {
    private String nombre;
    private String ubicacion;

    public Recurso(String nombre, String ubicacion){
        this.nombre = nombre;
        this.ubicacion = ubicacion;

    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getUbicacion(){
        return ubicacion;
    }
    public void setUbicacion(String ubicacion){
        this.ubicacion = ubicacion;
    }

    public void mostrarInfo(){
        System.out.println("Recurso--Nombre: " + nombre + ",ubicacion: " + ubicacion);
    }

    @Override
    public String toString(){
      return "Recurso{nombre='" + nombre + "', ubicacion='" + ubicacion + "'}";
    }
}
