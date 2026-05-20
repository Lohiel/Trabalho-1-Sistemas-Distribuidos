package service;

import model.MeiosDeHospedagem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HospedagemService {
    private final List<MeiosDeHospedagem> hospedagens = new ArrayList<>();

    public void adicionar(MeiosDeHospedagem hospedagem) {
        hospedagens.add(hospedagem);
    }

    public List<MeiosDeHospedagem> listar() {
        return Collections.unmodifiableList(hospedagens);
    }

    public MeiosDeHospedagem buscarPorId(int id) {
        for (MeiosDeHospedagem h : hospedagens) {
            if (h.getId() == id) return h;
        }
        return null;
    }

    public boolean marcarDisponivel(int id, boolean disponivel) {
        MeiosDeHospedagem h = buscarPorId(id);
        if (h == null) return false;
        h.setDisponivel(disponivel);
        return true;
    }
}
