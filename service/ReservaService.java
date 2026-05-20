package service;

import model.MeiosDeHospedagem;
import model.Reserva;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.LinkedHashMap;
import java.util.Map;

public class ReservaService implements Reservas {
    private final Map<Integer, Reserva> reservas = new LinkedHashMap<>();
    private final HospedagemService hospedagemService;

    public ReservaService(HospedagemService hospedagemService) {
        this.hospedagemService = hospedagemService;
    }

    @Override
    public String registrarReserva(Reserva reserva) {
        MeiosDeHospedagem hospedagem = hospedagemService.buscarPorId(reserva.getIdHospedagem());
        if (hospedagem == null) return "Hospedagem não encontrada.";
        if (!hospedagem.isDisponivel()) return "Hospedagem indisponível.";

        double valor = calcularValor(hospedagem, reserva.getDataEntrada(), reserva.getDataSaida());
        reserva.setValorTotal(valor);
        reserva.setStatus(Reserva.Status.CRIADA);
        reservas.put(reserva.getIdReserva(), reserva);
        hospedagem.setDisponivel(false);
        return "Reserva registrada com sucesso. Valor: R$ " + valor;
    }

    @Override
    public String cancelarReserva(int idReserva) {
        Reserva reserva = reservas.get(idReserva);
        if (reserva == null) return "Reserva não encontrada.";
        reserva.setStatus(Reserva.Status.CANCELADA);
        MeiosDeHospedagem hospedagem = hospedagemService.buscarPorId(reserva.getIdHospedagem());
        if (hospedagem != null) hospedagem.setDisponivel(true);
        return "Reserva cancelada com sucesso.";
    }

    @Override
    public String efetivarReserva(int idReserva) {
        Reserva reserva = reservas.get(idReserva);
        if (reserva == null) return "Reserva não encontrada.";
        reserva.setStatus(Reserva.Status.EFETIVADA);
        return "Reserva efetivada com sucesso.";
    }

    private double calcularValor(MeiosDeHospedagem hospedagem, String entrada, String saida) {
        LocalDate d1 = LocalDate.parse(entrada);
        LocalDate d2 = LocalDate.parse(saida);
        long dias = ChronoUnit.DAYS.between(d1, d2);
        if (dias <= 0) dias = 1;
        return dias * hospedagem.getDiariaBase();
    }

    public Map<Integer, Reserva> getReservas() {
        return reservas;
    }
}
