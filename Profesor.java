package Reservas;

public class Profesor extends Usuario {

    private String departamento;

    public Profesor(String id, String nombre, String departamento){
        super(id, nombre);
        this.departamento = departamento;
    }

    public String getDepartamento(){
        return departamento;
    }

    public void setDepartamento(String departamento){
        this.departamento = departamento;
    }

    public void mostrarDepartamento(){
        System.out.println("Departamento: " + departamento);

    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Departamento: " + departamento);
    }
    
}
