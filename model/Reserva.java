package model;

public class Reserva {
    public enum Status { CRIADA, CANCELADA, EFETIVADA }

    private int idReserva;
    private String nomeCliente;
    private String cpfCliente;
    private int idHospedagem;
    private String dataEntrada;
    private String dataSaida;
    private double valorTotal;
    private Status status;

    public Reserva() {
        this.status = Status.CRIADA;
    }

    public Reserva(int idReserva, String nomeCliente, String cpfCliente, int idHospedagem,
                   String dataEntrada, String dataSaida) {
        this.idReserva = idReserva;
        this.nomeCliente = nomeCliente;
        this.cpfCliente = cpfCliente;
        this.idHospedagem = idHospedagem;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.status = Status.CRIADA;
    }

    public int getIdReserva() { return idReserva; }
    public void setIdReserva(int idReserva) { this.idReserva = idReserva; }
    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
    public String getCpfCliente() { return cpfCliente; }
    public void setCpfCliente(String cpfCliente) { this.cpfCliente = cpfCliente; }
    public int getIdHospedagem() { return idHospedagem; }
    public void setIdHospedagem(int idHospedagem) { this.idHospedagem = idHospedagem; }
    public String getDataEntrada() { return dataEntrada; }
    public void setDataEntrada(String dataEntrada) { this.dataEntrada = dataEntrada; }
    public String getDataSaida() { return dataSaida; }
    public void setDataSaida(String dataSaida) { this.dataSaida = dataSaida; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva=" + idReserva +
                ", nomeCliente='" + nomeCliente + '\'' +
                ", cpfCliente='" + cpfCliente + '\'' +
                ", idHospedagem=" + idHospedagem +
                ", dataEntrada='" + dataEntrada + '\'' +
                ", dataSaida='" + dataSaida + '\'' +
                ", valorTotal=" + valorTotal +
                ", status=" + status +
                '}';
    }
}
