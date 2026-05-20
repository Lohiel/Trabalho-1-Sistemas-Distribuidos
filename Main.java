import model.*;
import service.*;
import stream.*;

import java.io.*;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        HospedagemService hs = new HospedagemService();
        hs.adicionar(new Hotel(1, "Hotel Pedra dos Ventos", "Casa da Joana, 100", "Quixadá", "CE", 120, 250.0, true, 4, true, true));
        hs.adicionar(new Pousada(2, "Pousada Serra", "Avenida Brasil, 200", "Quixadá", "CE", 40, 180.0, true, true, true, 8));
        hs.adicionar(new Motel(3, "Hotel Luar", "Rua Joaquim, 234", "Quixadá", "CE", 30, 150.0, true, true, true, true));

        ComplexoTuristico complexo = new ComplexoTuristico("Complexo Serra Azul");
        for (MeiosDeHospedagem h : hs.listar()) complexo.adicionar(h);

        System.out.println("=== COMPLEXO TURÍSTICO ===");
        System.out.println(complexo);

        ReservaService reservaService = new ReservaService(hs);
        Reserva reserva = new Reserva(1, "Lohan", "12345678900", 1, "2026-05-20", "2026-05-23");
        System.out.println(reservaService.registrarReserva(reserva));
        System.out.println(reservaService.efetivarReserva(1));

        System.out.println("\n=== STREAM BINÁRIO ===");
        MeiosDeHospedagem[] array = hs.listar().toArray(new MeiosDeHospedagem[0]);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        MeiosDeHospedagemOutputStream mos = new MeiosDeHospedagemOutputStream(baos);
        mos.escrever(array, array.length);

        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        MeiosDeHospedagemInputStream mis = new MeiosDeHospedagemInputStream(bais);
        List<MeiosDeHospedagem> lidos = mis.lerHospedagens();
        for (MeiosDeHospedagem h : lidos) {
            System.out.println(h);
        }

        try (FileOutputStream fos = new FileOutputStream("hospedagens.dat")) {
            new MeiosDeHospedagemOutputStream(fos).escrever(array, array.length);
        }
        try (FileInputStream fis = new FileInputStream("hospedagens.dat")) {
            List<MeiosDeHospedagem> doArquivo = new MeiosDeHospedagemInputStream(fis).lerHospedagens();
            System.out.println("\n=== LIDO DO ARQUIVO ===");
            doArquivo.forEach(System.out::println);
        }

        System.out.println("\nPronto. Para testar o TCP, rode network.Server e depois network.Client.");
    }
}
