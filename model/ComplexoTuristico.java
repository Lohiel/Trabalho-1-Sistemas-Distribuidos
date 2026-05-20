package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComplexoTuristico {
    private String nome;
    private final List<MeiosDeHospedagem> hospedagens = new ArrayList<>();

    public ComplexoTuristico() {
    }

    public ComplexoTuristico(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public List<MeiosDeHospedagem> getHospedagens() {
        return Collections.unmodifiableList(hospedagens);
    }

    public void adicionar(MeiosDeHospedagem hospedagem) {
        hospedagens.add(hospedagem);
    }

    public boolean removerPorId(int id) {
        return hospedagens.removeIf(h -> h.getId() == id);
    }

    public MeiosDeHospedagem buscarPorId(int id) {
        for (MeiosDeHospedagem h : hospedagens) {
            if (h.getId() == id) return h;
        }
        return null;
    }

    @Override
    public String toString() {
        return "ComplexoTuristico{" +
                "nome='" + nome + '\'' +
                ", hospedagens=" + hospedagens +
                '}';
    }
}
