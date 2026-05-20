package model;

public class Hotel extends MeiosDeHospedagem {
    private int quantidadeEstrelas;
    private boolean temCafeDaManha;
    private boolean temPiscina;

    public Hotel() {
        setCategoria("Hotel");
    }

    public Hotel(int id, String nome, String endereco, String cidade, String estado,
                 int capacidadeTotal, double diariaBase, boolean disponivel,
                 int quantidadeEstrelas, boolean temCafeDaManha, boolean temPiscina) {
        super(id, nome, endereco, cidade, estado, capacidadeTotal, diariaBase, disponivel, "Hotel");
        this.quantidadeEstrelas = quantidadeEstrelas;
        this.temCafeDaManha = temCafeDaManha;
        this.temPiscina = temPiscina;
    }

    public int getQuantidadeEstrelas() { return quantidadeEstrelas; }
    public void setQuantidadeEstrelas(int quantidadeEstrelas) { this.quantidadeEstrelas = quantidadeEstrelas; }
    public boolean isTemCafeDaManha() { return temCafeDaManha; }
    public void setTemCafeDaManha(boolean temCafeDaManha) { this.temCafeDaManha = temCafeDaManha; }
    public boolean isTemPiscina() { return temPiscina; }
    public void setTemPiscina(boolean temPiscina) { this.temPiscina = temPiscina; }

    @Override
    public String toString() {
        return "Hotel{" + super.toString() +
                ", estrelas=" + quantidadeEstrelas +
                ", cafeDaManha=" + temCafeDaManha +
                ", piscina=" + temPiscina +
                '}';
    }
}
