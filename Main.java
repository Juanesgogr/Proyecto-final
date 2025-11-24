package Reservas;

public class Main {
    public static void main(String[] args) {

        Estudiante est = new Estudiante("EST-219", "Laura Méndez", "Tecnología en Análisis de Datos");

        Profesor prof = new Profesor("PRF-874", "Sebastián Ruíz", "Ingeniería Electrónica");

        Sala sala = new Sala("Laboratorio Sigma 204", "Edificio de Innovación - Piso 2", 26);

        Reserva r1 = new Reserva(est, sala, "2025-05-18", "09:20");
        Reserva r2 = new Reserva(prof, sala, "2025-05-19", "13:40");

        SistemaReservas sistema = new SistemaReservas();

        sistema.agregarReserva(r1);
        sistema.agregarReserva(r2);

        sistema.listarReservas();
    }
}
