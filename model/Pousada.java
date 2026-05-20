package model;

public class Pousada extends MeiosDeHospedagem {
    private boolean ambienteFamiliar;
    private boolean temAreaVerde;
    private int quantidadeChales;

    public Pousada() {
        setCategoria("Pousada");
    }

    public Pousada(int id, String nome, String endereco, String cidade, String estado,
                   int capacidadeTotal, double diariaBase, boolean disponivel,
                   boolean ambienteFamiliar, boolean temAreaVerde, int quantidadeChales) {
        super(id, nome, endereco, cidade, estado, capacidadeTotal, diariaBase, disponivel, "Pousada");
        this.ambienteFamiliar = ambienteFamiliar;
        this.temAreaVerde = temAreaVerde;
        this.quantidadeChales = quantidadeChales;
    }

    public boolean isAmbienteFamiliar() { return ambienteFamiliar; }
    public void setAmbienteFamiliar(boolean ambienteFamiliar) { this.ambienteFamiliar = ambienteFamiliar; }
    public boolean isTemAreaVerde() { return temAreaVerde; }
    public void setTemAreaVerde(boolean temAreaVerde) { this.temAreaVerde = temAreaVerde; }
    public int getQuantidadeChales() { return quantidadeChales; }
    public void setQuantidadeChales(int quantidadeChales) { this.quantidadeChales = quantidadeChales; }

    @Override
    public String toString() {
        return "Pousada{" + super.toString() +
                ", ambienteFamiliar=" + ambienteFamiliar +
                ", areaVerde=" + temAreaVerde +
                ", chales=" + quantidadeChales +
                '}';
    }
}
