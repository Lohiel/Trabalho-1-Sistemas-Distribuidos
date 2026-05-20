package stream;

import model.MeiosDeHospedagem;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MeiosDeHospedagemInputStream extends InputStream {
    private final DataInputStream in;

    public MeiosDeHospedagemInputStream(InputStream origem) {
        this.in = new DataInputStream(origem);
    }

    public List<MeiosDeHospedagem> lerHospedagens() throws IOException {
        int quantidade = in.readInt();
        List<MeiosDeHospedagem> lista = new ArrayList<>();
        for (int i = 0; i < quantidade; i++) {
            String categoria = readString();
            int id = in.readInt();
            String nome = readString();
            String cidade = readString();
            String estado = readString();
            String endereco = readString();
            int capacidadeTotal = in.readInt();
            double diariaBase = in.readDouble();
            boolean disponivel = in.readBoolean();
            MeiosDeHospedagem h = new MeiosDeHospedagem(id, nome, endereco, cidade, estado, capacidadeTotal, diariaBase, disponivel, categoria);
            lista.add(h);
        }
        return lista;
    }

    private String readString() throws IOException {
        int length = in.readInt();
        byte[] bytes = new byte[length];
        in.readFully(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }

    @Override
    public int read() throws IOException {
        return in.read();
    }
}
