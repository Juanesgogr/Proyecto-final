package Reservas;

public class Estudiante extends Usuario {
    private String programa;

    public Estudiante(String id, String nombre, String programa){
        super(id, nombre);
        this.programa = programa;
    }
    public String getPrograma(){
        return programa;
    }
    public void setPrograma(String programa){
        this.programa = programa;
    }

    public void mostrarPrograma(){
        System.out.println("Programa academico: " + programa);
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
         System.out.println("Programa academico: " + programa);
    }
    
}
