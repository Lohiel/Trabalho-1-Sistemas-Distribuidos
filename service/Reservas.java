package service;

import model.Reserva;

public interface Reservas {
    String registrarReserva(Reserva reserva);
    String cancelarReserva(int idReserva);
    String efetivarReserva(int idReserva);
}
