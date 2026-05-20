package model;

public class MeiosDeHospedagem {
    private int id;
    private String nome;
    private String endereco;
    private String cidade;
    private String estado;
    private int capacidadeTotal;
    private double diariaBase;
    private boolean disponivel;
    private String categoria;

    public MeiosDeHospedagem() {
    }

    public MeiosDeHospedagem(int id, String nome, String endereco, String cidade, String estado,
                             int capacidadeTotal, double diariaBase, boolean disponivel, String categoria) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
        this.capacidadeTotal = capacidadeTotal;
        this.diariaBase = diariaBase;
        this.disponivel = disponivel;
        this.categoria = categoria;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public int getCapacidadeTotal() { return capacidadeTotal; }
    public void setCapacidadeTotal(int capacidadeTotal) { this.capacidadeTotal = capacidadeTotal; }
    public double getDiariaBase() { return diariaBase; }
    public void setDiariaBase(double diariaBase) { this.diariaBase = diariaBase; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public String toString() {
        return "MeiosDeHospedagem{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cidade='" + cidade + '\'' +
                ", estado='" + estado + '\'' +
                ", diariaBase=" + diariaBase +
                ", disponivel=" + disponivel +
                ", categoria='" + categoria + '\'' +
                '}';
    }
}
