package ithub.domain;

public class ReservaLocacao {
    public enum StatusReserva {
        PENDENTE, CONFIRMADA, CANCELADA, FINALIZADA
    }

    private final String id;
    private final Usuario locatario;
    private final Usuario locador;
    private final String codigoEquipamento;
    private final int diasLocacao;
    private final double valorTotal;
    private final double valorRepasseLocador;
    private final double taxaPlataforma;
    private StatusReserva status;

    public ReservaLocacao(String id, Usuario locatario, Usuario locador, String codigoEquipamento,
                          int diasLocacao, double valorTotal, double valorRepasseLocador, double taxaPlataforma) {
        this.id = id;
        this.locatario = locatario;
        this.locador = locador;
        this.codigoEquipamento = codigoEquipamento;
        this.diasLocacao = diasLocacao;
        this.valorTotal = valorTotal;
        this.valorRepasseLocador = valorRepasseLocador;
        this.taxaPlataforma = taxaPlataforma;
        this.status = StatusReserva.CONFIRMADA;
    }

    public String getId() { return id; }
    public Usuario getLocatario() { return locatario; }
    public Usuario getLocador() { return locador; }
    public String getCodigoEquipamento() { return codigoEquipamento; }
    public int getDiasLocacao() { return diasLocacao; }
    public double getValorTotal() { return valorTotal; }
    public double getValorRepasseLocador() { return valorRepasseLocador; }
    public double getTaxaPlataforma() { return taxaPlataforma; }
    public StatusReserva getStatus() { return status; }

    public void cancelar() {
        if (this.status == StatusReserva.FINALIZADA) {
            throw new IllegalStateException("Não é possível cancelar uma locação já finalizada.");
        }
        this.status = StatusReserva.CANCELADA;
    }

    public void finalizar() {
        if (this.status != StatusReserva.CONFIRMADA) {
            throw new IllegalStateException("Apenas reservas confirmadas podem ser finalizadas.");
        }
        this.status = StatusReserva.FINALIZADA;
    }
}