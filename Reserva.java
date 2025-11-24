package Reservas;

public class Reserva {
    private Usuario usuario;
    private Recurso recurso;
    private String fecha;
    private String hora;

    public Reserva(Usuario usuario, Recurso recurso, String fecha, String hora){
        this.usuario = usuario;
        this.recurso = recurso;
        this.fecha = fecha;
        this.hora = hora;
    }
    
    public Usuario getUsuario(){
        return usuario;
    
    }
    public void setUsuario(Usuario usuario){
        this.usuario = usuario;
    }

    public Recurso getRecurso(){
        return recurso;
    }
    public void setRecurso(Recurso recurso){
        this.recurso = recurso;
    }

    public String getFecha(){
        return fecha;
    }
    public void setFecha(String fecha){
        this.fecha = fecha;
    }

    public String getHora(){
        return hora;
    }
    public void setHora(String hora){
        this.hora = hora;
    }

        public void mostrarInfo() {
        System.out.println("... Reserva ...");
        usuario.mostrarInfo();
        recurso.mostrarInfo();
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
    }

        @Override
    public String toString() {
        return "Reserva{usuario=" + usuario + ", recurso:" + recurso +
               ", fecha='" + fecha + "', hora='" + hora + "'}";
    }
}
