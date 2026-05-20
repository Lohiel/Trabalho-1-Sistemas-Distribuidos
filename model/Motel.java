package model;

public class Motel extends MeiosDeHospedagem {
    private boolean temGaragemPrivativa;
    private boolean suiteComHidromassagem;
    private boolean atendimento24h;

    public Motel() {
        setCategoria("Motel");
    }

    public Motel(int id, String nome, String endereco, String cidade, String estado,
                 int capacidadeTotal, double diariaBase, boolean disponivel,
                 boolean temGaragemPrivativa, boolean suiteComHidromassagem, boolean atendimento24h) {
        super(id, nome, endereco, cidade, estado, capacidadeTotal, diariaBase, disponivel, "Motel");
        this.temGaragemPrivativa = temGaragemPrivativa;
        this.suiteComHidromassagem = suiteComHidromassagem;
        this.atendimento24h = atendimento24h;
    }

    public boolean isTemGaragemPrivativa() { return temGaragemPrivativa; }
    public void setTemGaragemPrivativa(boolean temGaragemPrivativa) { this.temGaragemPrivativa = temGaragemPrivativa; }
    public boolean isSuiteComHidromassagem() { return suiteComHidromassagem; }
    public void setSuiteComHidromassagem(boolean suiteComHidromassagem) { this.suiteComHidromassagem = suiteComHidromassagem; }
    public boolean isAtendimento24h() { return atendimento24h; }
    public void setAtendimento24h(boolean atendimento24h) { this.atendimento24h = atendimento24h; }

    @Override
    public String toString() {
        return "Motel{" + super.toString() +
                ", garagemPrivativa=" + temGaragemPrivativa +
                ", hidromassagem=" + suiteComHidromassagem +
                ", atendimento24h=" + atendimento24h +
                '}';
    }
}
