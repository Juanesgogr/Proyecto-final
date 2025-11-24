package Reservas;

import java.util.ArrayList;

public class SistemaReservas {

    private ArrayList<Reserva> reservas;

    public SistemaReservas() {
        reservas = new ArrayList<>();
    }

    public void agregarReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public void listarReservas() {
        System.out.println("... Lista de Reservas ...");
        for (Reserva r : reservas) {
            r.mostrarInfo();
            System.out.println("..............");
        }
    }
}
