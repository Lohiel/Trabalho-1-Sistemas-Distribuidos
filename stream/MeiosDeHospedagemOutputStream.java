package stream;

import model.MeiosDeHospedagem;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class MeiosDeHospedagemOutputStream extends OutputStream {
    private final DataOutputStream out;

    public MeiosDeHospedagemOutputStream(OutputStream destino) {
        this.out = new DataOutputStream(destino);
    }

    public void escrever(MeiosDeHospedagem[] hospedagens, int quantidade) throws IOException {
        out.writeInt(quantidade);
        for (int i = 0; i < quantidade; i++) {
            MeiosDeHospedagem h = hospedagens[i];
            writeString(h.getCategoria());
            out.writeInt(h.getId());
            writeString(h.getNome());
            writeString(h.getCidade());
            writeString(h.getEstado());
            writeString(h.getEndereco());
            out.writeInt(h.getCapacidadeTotal());
            out.writeDouble(h.getDiariaBase());
            out.writeBoolean(h.isDisponivel());
        }
        out.flush();
    }

    private void writeString(String value) throws IOException {
        byte[] bytes = value == null ? new byte[0] : value.getBytes(StandardCharsets.UTF_8);
        out.writeInt(bytes.length);
        out.write(bytes);
    }

    @Override
    public void write(int b) throws IOException {
        out.write(b);
    }
}
