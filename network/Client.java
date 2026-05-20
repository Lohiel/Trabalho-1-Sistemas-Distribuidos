package network;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    private final String host;
    private final int porta;

    public Client(String host, int porta) {
        this.host = host;
        this.porta = porta;
    }

    public Response send(Request request) throws Exception {
        try (Socket socket = new Socket(host, porta);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out.println(request.toJson());
            String responseJson = in.readLine();
            return Response.fromJson(responseJson);
        }
    }

    private static Request montarRequest(Scanner sc) {
        System.out.println("\n=== MENU DE OPERAÇÕES ===");
        System.out.println("1 - LISTAR");
        System.out.println("2 - RESERVAR");
        System.out.println("3 - CANCELAR");
        System.out.println("4 - EFETIVAR");
        System.out.println("0 - SAIR");
        System.out.print("Escolha: ");

        String opcao = sc.nextLine().trim();

        switch (opcao) {
            case "1":
            case "LISTAR":
                return new Request("LISTAR", 0, 0, "", "", "", "");

            case "2":
            case "RESERVAR":
                System.out.print("ID da hospedagem: ");
                int idHospedagem = Integer.parseInt(sc.nextLine().trim());

                System.out.print("ID da reserva: ");
                int idReserva = Integer.parseInt(sc.nextLine().trim());

                System.out.print("Nome do cliente: ");
                String nome = sc.nextLine();

                System.out.print("CPF do cliente: ");
                String cpf = sc.nextLine();

                System.out.print("Data de entrada (yyyy-MM-dd): ");
                String entrada = sc.nextLine();

                System.out.print("Data de saída (yyyy-MM-dd): ");
                String saida = sc.nextLine();

                return new Request("RESERVAR", idHospedagem, idReserva, nome, cpf, entrada, saida);

            case "3":
            case "CANCELAR":
                System.out.print("ID da reserva: ");
                int idReservaCancelar = Integer.parseInt(sc.nextLine().trim());
                return new Request("CANCELAR", 0, idReservaCancelar, "", "", "", "");

            case "4":
            case "EFETIVAR":
                System.out.print("ID da reserva: ");
                int idReservaEfetivar = Integer.parseInt(sc.nextLine().trim());
                return new Request("EFETIVAR", 0, idReservaEfetivar, "", "", "", "");

            case "0":
                return null;

            default:
                System.out.println("Opção inválida.");
                return new Request("INVALIDA", 0, 0, "", "", "", "");
        }
    }

    public static void main(String[] args) throws Exception {
        Client client = new Client("localhost", 5000);
        Scanner sc = new Scanner(System.in);

        while (true) {
            Request request = montarRequest(sc);

            if (request == null) {
                System.out.println("Saindo...");
                break;
            }

            if ("INVALIDA".equalsIgnoreCase(request.getOperacao())) {
                continue;
            }

            Response response = client.send(request);
            System.out.println("\nResposta do servidor:");
            System.out.println(response.toJson());
        }

        sc.close();
    }
}