package network;

import model.MeiosDeHospedagem;
import model.Reserva;
import service.HospedagemService;
import service.ReservaService;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.stream.Collectors;

public class Server {
    private final HospedagemService hospedagemService;
    private final ReservaService reservaService;
    private final int porta;

    public Server(int porta, HospedagemService hospedagemService, ReservaService reservaService) {
        this.porta = porta;
        this.hospedagemService = hospedagemService;
        this.reservaService = reservaService;
    }

    public void start() throws Exception {
        try (ServerSocket serverSocket = new ServerSocket(porta)) {
            System.out.println("Servidor ouvindo na porta " + porta);
            while (true) {
                Socket socket = serverSocket.accept();
                new Thread(() -> handle(socket)).start();
            }
        }
    }

    private void handle(Socket socket) {
        try (socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            String json = in.readLine();
            Request request = Request.fromJson(json);
            Response response = process(request);
            out.println(response.toJson());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Response process(Request request) {
        String op = request.getOperacao().toUpperCase();
        switch (op) {
            case "LISTAR":
                String dados = hospedagemService.listar().stream()
                        .map(MeiosDeHospedagem::toString)
                        .collect(Collectors.joining(" || "));
                return new Response(true, "Lista enviada", 0.0, dados);
            case "RESERVAR": {
                Reserva reserva = new Reserva(request.getIdReserva(), request.getNomeCliente(), request.getCpfCliente(),
                        request.getIdHospedagem(), request.getDataEntrada(), request.getDataSaida());
                String msg = reservaService.registrarReserva(reserva);
                return new Response(msg.toLowerCase().contains("sucesso"), msg, reserva.getValorTotal(), reserva.toString());
            }
            case "CANCELAR": {
                String msg = reservaService.cancelarReserva(request.getIdReserva());
                return new Response(msg.toLowerCase().contains("sucesso"), msg, 0.0, "");
            }
            case "EFETIVAR": {
                String msg = reservaService.efetivarReserva(request.getIdReserva());
                return new Response(msg.toLowerCase().contains("sucesso"), msg, 0.0, "");
            }
            default:
                return new Response(false, "Operação inválida", 0.0, "");
        }
    }

    public static void main(String[] args) throws Exception {
        HospedagemService hs = DemoData.criarHospedagens();
        ReservaService rs = new ReservaService(hs);
        new Server(5000, hs, rs).start();
    }

    // Pequena classe auxiliar para manter o servidor pronto para uso.
    public static class DemoData {
        public static HospedagemService criarHospedagens() {
            HospedagemService hs = new HospedagemService();
            hs.adicionar(new model.Hotel(1, "Hotel Mar Azul", "Rua A, 100", "Quixadá", "CE", 120, 250.0, true, 4, true, true));
            hs.adicionar(new model.Pousada(2, "Pousada Serra", "Av. B, 200", "Quixadá", "CE", 40, 180.0, true, true, true, 8));
            hs.adicionar(new model.Motel(3, "Motel Lua", "BR-020", "Quixadá", "CE", 30, 150.0, true, true, true, true));
            return hs;
        }
    }
}
